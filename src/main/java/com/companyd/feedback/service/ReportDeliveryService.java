package com.companyd.feedback.service;

import com.companyd.feedback.exception.EmailDeliveryException;
import com.companyd.feedback.model.LecturerInCharge;
import com.companyd.feedback.model.Report;
import com.companyd.feedback.model.StaffUser;
import com.companyd.feedback.repository.StaffUserRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ReportDeliveryService {

    private final StaffUserRepository staffRepository;
    private final NotificationService notificationService;

    @Value("${feedback.reports-directory:reports}")
    private String reportDirectory;

    public ReportDeliveryService(
            StaffUserRepository staffRepository,
            NotificationService notificationService) {

        this.staffRepository = staffRepository;
        this.notificationService = notificationService;
    }

    public void sendApprovedReport(Report report)
            throws EmailDeliveryException {

        StaffUser recipient = staffRepository
                .findById(report.getLicId()).orElse(null);

        if (!(recipient instanceof LecturerInCharge)) {
            throw new EmailDeliveryException(
                    "Assigned lecturer not found.");
        }

        try {
            Path root = Path.of(reportDirectory).toRealPath();
            Path file = Path.of(report.getFilePath()).toRealPath();

            if (!file.startsWith(root)
                    || !Files.isRegularFile(file)
                    || !file.toString().toLowerCase().endsWith(".pdf")) {

                throw new EmailDeliveryException(
                        "Report PDF is invalid.");
            }

        } catch (IOException e) {
            throw new EmailDeliveryException(
                    "Report PDF could not be found.", e);
        }

        notificationService.sendApprovedReport(
                report, recipient.getEmail());
    }
}