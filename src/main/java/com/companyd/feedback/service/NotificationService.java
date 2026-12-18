package com.companyd.feedback.service;

import com.companyd.feedback.exception.EmailDeliveryException;
import com.companyd.feedback.exception.ReportNotApprovedException;
import com.companyd.feedback.model.Report;

/** Contract for anything that can send an approved report to a recipient. */
public interface NotificationService {
    void sendApprovedReport(Report report, String recipient)
            throws EmailDeliveryException, ReportNotApprovedException;
}

