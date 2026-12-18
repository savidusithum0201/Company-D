package com.companyd.feedback.service.report;

import java.util.List;
import java.util.Objects;

/** Display-ready data supplied by the analysis module; not a new AnalysisResult. */
public record ReportData(String summary, List<Metric> metrics,
                         List<String> anonymousComments, String methodology) {
    public ReportData {
        Objects.requireNonNull(summary, "summary");
        metrics = List.copyOf(metrics);
        anonymousComments = List.copyOf(anonymousComments);
        Objects.requireNonNull(methodology, "methodology");
    }

    public record Metric(String label, String value) {
        public Metric {
            Objects.requireNonNull(label, "label");
            Objects.requireNonNull(value, "value");
        }
    }
}
