package com.companyd.feedback.service;

import com.companyd.feedback.exception.EmailDeliveryException;
import com.companyd.feedback.exception.ReportNotApprovedException;
import com.companyd.feedback.model.DeliveryStatus;
import com.companyd.feedback.model.EmailDelivery;
import com.companyd.feedback.model.Report;
import com.companyd.feedback.model.ReportStatus;
import com.companyd.feedback.repository.EmailDeliveryRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.io.File;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

/** Emails approved reports to the LIC, with retries and stored delivery status. */
@Service
public class EmailNotificationService implements NotificationService {

    private final JavaMailSender mailSender;
    private final EmailDeliveryRepository deliveryRepository;
    private final int maximumRetries;
    private final String fromAddress;

    public EmailNotificationService(
            JavaMailSender mailSender,
            EmailDeliveryRepository deliveryRepository,
            @Value("${app.mail.max-retries:3}") int maximumRetries,
            @Value("${app.mail.from:reports@feedback.local}") String fromAddress) {
        this.mailSender = mailSender;
        this.deliveryRepository = deliveryRepository;
        this.maximumRetries = maximumRetries;
        this.fromAddress = fromAddress;
    }

    @Override
        public void sendApprovedReport(Report report, String recipient)
            throws EmailDeliveryException, ReportNotApprovedException {

        //  never email before approval rule
        if (report.getStatus() != ReportStatus.APPROVED) {
            throw new ReportNotApprovedException("Report is not approved");
        }

        EmailDelivery delivery = new EmailDelivery(report.getReportId());
        Exception lastError = null;

        for (int attempt = 1; attempt <= maximumRetries; attempt++) {
            try {
                send(report, recipient);
                delivery.recordAttempt(DeliveryStatus.SENT);
                deliveryRepository.save(delivery);
                return;
            } catch (MessagingException | MailException e) {
                lastError = e;
                delivery.recordAttempt(attempt < maximumRetries
                        ? DeliveryStatus.RETRYING : DeliveryStatus.FAILED);
                deliveryRepository.save(delivery);
            }
        }
        throw new EmailDeliveryException(
                "Email failed after " + maximumRetries + " attempts", lastError);
    }

    private void send(Report report, String recipient) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setFrom(fromAddress);
        helper.setTo(recipient);
        helper.setSubject("Student Feedback Report - Approved");
        helper.setText("Dear Lecturer,\n\nPlease find the approved feedback "
                + "report attached.\n\nFaculty of Engineering");
        helper.addAttachment("report.pdf", new File(report.getFilePath()));
        mailSender.send(message);
    }
}