package com.companyd.feedback.service.report;

import com.companyd.feedback.ReportGenerator;
import com.companyd.feedback.dto.AnalysisResult;
import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.model.Report;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Objects;
import java.nio.file.StandardOpenOption;
import java.util.function.BiFunction;

/** Optional exporter implementing exactly the same interface as PDF. */
public final class HtmlReportGenerator implements ReportGenerator {
    private final ReportStorage storage;
    private final BiFunction<AnalysisResult, FeedbackSession, ReportData> dataMapper;

    public HtmlReportGenerator(ReportStorage storage,
            BiFunction<AnalysisResult, FeedbackSession, ReportData> dataMapper) {
        this.storage = Objects.requireNonNull(storage);
        this.dataMapper = Objects.requireNonNull(dataMapper);
    }

    @Override
    public Report generate(AnalysisResult result, FeedbackSession session) {
        ReportData data = Objects.requireNonNull(dataMapper.apply(
                Objects.requireNonNull(result), Objects.requireNonNull(session)));
        StringBuilder html = new StringBuilder("""
            <!doctype html><html lang="en"><head><meta charset="utf-8">
            <meta name="viewport" content="width=device-width, initial-scale=1">
            <title>Student feedback report</title>
            <style>
            body{font:16px/1.6 Arial,sans-serif;color:#172b3b;max-width:850px;margin:40px auto;padding:0 22px}
            header{border-bottom:3px solid #2a596f;padding:20px 0}
            h1,h2{line-height:1.2}table{border-collapse:collapse;width:100%}
            th,td{border:1px solid #a1b3bd;padding:12px;text-align:left;overflow-wrap:anywhere}
            th{background:#e8f0f4}p,li{white-space:pre-wrap;overflow-wrap:anywhere}
            @media print{body{margin:0}header{break-after:page}tr{break-inside:avoid}}
            </style></head><body>
            <header><h1>Student feedback report</h1>
            <p>Anonymous Student Feedback System | Company D</p>
            """);
        html.append("<p>Session ID: ").append(escape(display(session.getSessionId()))).append("</p>")
            .append("<p>Semester: ").append(escape(display(session.getSemester()))).append("</p>")
            .append("<p>Open date: ").append(escape(display(session.getOpenDate()))).append("</p>")
            .append("<p>Close date: ").append(escape(display(session.getCloseDate()))).append("</p>")
            .append("<p>Session status: ").append(escape(display(session.getStatus()))).append("</p>")
            .append("<p>Generated at: ").append(escape(LocalDateTime.now().toString())).append("</p></header>")
            .append("<main><h2>1. Executive summary</h2><p>").append(escape(data.summary())).append("</p>")
            .append("<h2>2. Analysis tables</h2><table><thead><tr><th scope=\"col\">Metric</th><th scope=\"col\">Value</th></tr></thead><tbody>");
        if (data.metrics().isEmpty()) html.append("<tr><td>Analysis metrics</td><td>No results available</td></tr>");
        for (ReportData.Metric row : data.metrics()) {
            html.append("<tr><td>").append(escape(row.label()))
                .append("</td><td>").append(escape(row.value())).append("</td></tr>");
        }
        html.append("</tbody></table><h2>3. Comments appendix</h2>");
        if (data.anonymousComments().isEmpty()) {
            html.append("<p>No approved anonymous comments available.</p>");
        } else {
            html.append("<ol>");
            for (String comment : data.anonymousComments())
                html.append("<li>").append(escape(comment)).append("</li>");
            html.append("</ol>");
        }
        html.append("<h2>4. Methodology note</h2><p>").append(escape(data.methodology()))
            .append("</p></main></body></html>");
        try {
            Path file = Objects.requireNonNull(storage.allocate(session, "html"));
            Files.writeString(file, html, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
            return Objects.requireNonNull(storage.complete(session, file));
        } catch (IOException ex) {
            throw new UncheckedIOException("Unable to create HTML report", ex);
        }
    }

    private String display(Object value) {
        return value == null ? "Not available" : value.toString();
    }

    // Prevent data and student comments from being interpreted as HTML.
    private String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}
