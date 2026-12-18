package com.companyd.feedback.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.companyd.feedback.exception.EmailDeliveryException;
import com.companyd.feedback.exception.ReportNotApprovedException;
import com.companyd.feedback.model.EmailDelivery;
import com.companyd.feedback.model.Report;
import com.companyd.feedback.model.ReportStatus;
import com.companyd.feedback.repository.EmailDeliveryRepository;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;

class EmailNotificationServiceTest {

    private final JavaMailSender mailSender = mock(JavaMailSender.class);
    private final EmailDeliveryRepository repository = mock(EmailDeliveryRepository.class);
    private final EmailNotificationService service =
            new EmailNotificationService(mailSender, repository, 3, "from@test.local");

    private Report reportWith(ReportStatus status, String path) {
        Report report = mock(Report.class);
        when(report.getStatus()).thenReturn(status);
        when(report.getReportId()).thenReturn("R1");
        when(report.getFilePath()).thenReturn(path);
        return report;
    }

    @Test
    void notApprovedReportIsNeverEmailed() {
        Report report = reportWith(ReportStatus.PENDING_APPROVAL, "x.pdf");
        assertThrows(ReportNotApprovedException.class,
                () -> service.sendApprovedReport(report, "lic@test.local"));
        verify(mailSender, never()).send(any(MimeMessage.class));
    }

    @Test
    void approvedReportIsSentAndRecorded(@TempDir Path dir) throws Exception {
        File pdf = Files.createFile(dir.resolve("r.pdf")).toFile();
        when(mailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        service.sendApprovedReport(reportWith(ReportStatus.APPROVED, pdf.getPath()),
                "lic@test.local");
        verify(mailSender, times(1)).send(any(MimeMessage.class));
        verify(repository, atLeastOnce()).save(any(EmailDelivery.class));
    }

    @Test
    void failuresAreRetriedThenReported(@TempDir Path dir) throws Exception {
        File pdf = Files.createFile(dir.resolve("r.pdf")).toFile();
        when(mailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        doThrow(new MailSendException("down")).when(mailSender).send(any(MimeMessage.class));
        assertThrows(EmailDeliveryException.class,
                () -> service.sendApprovedReport(
                        reportWith(ReportStatus.APPROVED, pdf.getPath()), "lic@test.local"));
        verify(mailSender, times(3)).send(any(MimeMessage.class));
    }
}