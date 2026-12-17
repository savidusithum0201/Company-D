package com.companyd.feedback.service;

import com.companyd.feedback.exception.EmailDeliveryException;

/** Contract for anything that can send an approved report to a recipient. */
public interface NotificationService {

    void sendApprovedReport(Object report, String recipient)
            throws EmailDeliveryException;
}