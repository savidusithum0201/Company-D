package com.companyd.feedback.repository;

import com.companyd.feedback.model.Report;
import com.companyd.feedback.model.ReportStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository
        extends JpaRepository<Report, String> {

    List<Report> findByStatus(ReportStatus status);

    List<Report> findByLicIdAndStatus(
            Long licId, ReportStatus status);
}