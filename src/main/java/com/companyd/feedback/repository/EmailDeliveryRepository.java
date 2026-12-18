package com.companyd.feedback.repository;

import com.companyd.feedback.model.EmailDelivery;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/** Database access for email delivery records. */
public interface EmailDeliveryRepository extends JpaRepository<EmailDelivery, Long> {

    Optional<EmailDelivery> findByReportId(String reportId);
}