package com.companyd.feedback.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedback_sessions")
public class FeedbackSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sessionId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;

    @Column(nullable = false)
    private String semester;

    private int enrolledStudents;

    @Column(nullable = false)
    private LocalDateTime openingDate;

    @Column(nullable = false)
    private LocalDateTime closingDate;

    @Enumerated(EnumType.STRING)
    private SessionStatus status = SessionStatus.SCHEDULED;

    private boolean manuallyClosed = false;

    public FeedbackSession() {
    }

    public FeedbackSession(Module module, String semester,
                           int enrolledStudents,
                           LocalDateTime openingDate,
                           LocalDateTime closingDate) {

        this.module = module;
        this.semester = semester;
        this.enrolledStudents = enrolledStudents;
        this.openingDate = openingDate;
        this.closingDate = closingDate;

        updateStatus();
    }

    public void updateStatus() {

        LocalDateTime now = LocalDateTime.now();

        if (manuallyClosed || !now.isBefore(closingDate)) {
            status = SessionStatus.CLOSED;

        } else if (now.isBefore(openingDate)) {
            status = SessionStatus.SCHEDULED;

        } else {
            status = SessionStatus.OPEN;
        }
    }

    public void closeSession() {
        manuallyClosed = true;
        status = SessionStatus.CLOSED;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(int enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDateTime openingDate) {
        this.openingDate = openingDate;
    }

    public LocalDateTime getClosingDate() {
        return closingDate;
    }

    public void setClosingDate(LocalDateTime closingDate) {
        this.closingDate = closingDate;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public boolean isManuallyClosed() {
        return manuallyClosed;
    }
}