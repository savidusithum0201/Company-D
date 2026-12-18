package com.companyd.feedback.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ReportDTO {

    private Long reportId;

    private Long sessionId;

    private String reportTitle;

    private int totalResponses;

    private BigDecimal averageRating;

    private String reportContent;

    private LocalDateTime generatedAt;

    private String status;

    public ReportDTO() {
    }

    public ReportDTO(Long reportId, Long sessionId,
                     String reportTitle, int totalResponses,
                     BigDecimal averageRating, String reportContent,
                     LocalDateTime generatedAt, String status) {

        this.reportId = reportId;
        this.sessionId = sessionId;
        this.reportTitle = reportTitle;
        this.totalResponses = totalResponses;
        this.averageRating = averageRating;
        this.reportContent = reportContent;
        this.generatedAt = generatedAt;
        this.status = status;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getReportTitle() {
        return reportTitle;
    }

    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public int getTotalResponses() {
        return totalResponses;
    }

    public void setTotalResponses(int totalResponses) {
        this.totalResponses = totalResponses;
    }

    public BigDecimal getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(BigDecimal averageRating) {
        this.averageRating = averageRating;
    }

    public String getReportContent() {
        return reportContent;
    }

    public void setReportContent(String reportContent) {
        this.reportContent = reportContent;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
