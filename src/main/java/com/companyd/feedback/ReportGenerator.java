package com.companyd.feedback;

// Confirm these two proposed packages with the analysis and report teammates.
import com.companyd.feedback.dto.AnalysisResult;
import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.model.Report;

/** The exact report-generation operation from the G22 UML. */
public interface ReportGenerator {
    Report generate(AnalysisResult result, FeedbackSession session);
}
