package com.companyd.feedback.service.report;

import com.companyd.feedback.ReportGenerator;
import com.companyd.feedback.dto.AnalysisResult;
import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.model.Report;

import java.awt.Color;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.io.OutputStream;
import java.nio.file.StandardOpenOption;
import java.util.function.BiFunction;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

/** PDFBox 2.x implementation of the ReportGenerator contract. */
public final class PdfReportGenerator implements ReportGenerator {

    private final ReportStorage storage;
    private final BiFunction<AnalysisResult, FeedbackSession, ReportData> dataMapper;
    private final ExtraPages extraPages;

    // Optional chart hook for Part 2. The default does not generate charts.
    @FunctionalInterface
    public interface ExtraPages {
        void append(PDDocument pdf, AnalysisResult result, FeedbackSession session)
                throws IOException;
    }

    public PdfReportGenerator(ReportStorage storage,
            BiFunction<AnalysisResult, FeedbackSession, ReportData> dataMapper) {
        this(storage, dataMapper, (pdf, result, session) -> {});
    }

    public PdfReportGenerator(ReportStorage storage,
            BiFunction<AnalysisResult, FeedbackSession, ReportData> dataMapper,
            ExtraPages extraPages) {
        this.storage = Objects.requireNonNull(storage);
        this.dataMapper = Objects.requireNonNull(dataMapper);
        this.extraPages = Objects.requireNonNull(extraPages);
    }

    @Override
    public Report generate(AnalysisResult result, FeedbackSession session) {
        ReportData data = Objects.requireNonNull(dataMapper.apply(
                Objects.requireNonNull(result), Objects.requireNonNull(session)));
        String created = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        try {
            // Part 2 supplies file name and storage location.
            Path file = Objects.requireNonNull(storage.allocate(session, "pdf"));
            try (PDDocument pdf = new PDDocument()) {
                try (Layout layout = new Layout(pdf)) {
                    addCoverPage(layout, session, created);
                    addSummary(layout, data);
                    addTables(layout, data);
                    layout.close();
                    // Part 2 can add its own chart pages here.
                    extraPages.append(pdf, result, session);
                    addCommentsAppendix(layout, data);
                    addMethodologyNote(layout, data);
                }
                // CREATE_NEW prevents accidental overwriting of another report.
                try (OutputStream out = Files.newOutputStream(file,
                        StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE)) {
                    pdf.save(out);
                }
            }
            // Part 2 creates/returns its Report object after the file is saved.
            return Objects.requireNonNull(storage.complete(session, file));
        } catch (IOException ex) {
            throw new UncheckedIOException("Unable to create PDF report", ex);
        }
    }

    private void addCoverPage(Layout page, FeedbackSession session, String date)
            throws IOException {
        page.startSection("Student feedback report");
        page.paragraph("Anonymous Student Feedback System | Company D");
        // These getters are from Company-D's actual FeedbackSession.java.
        page.paragraph("Session ID: " + display(session.getSessionId()));
        page.paragraph("Semester: " + display(session.getSemester()));
        page.paragraph("Open date: " + display(session.getOpenDate()));
        page.paragraph("Close date: " + display(session.getCloseDate()));
        page.paragraph("Session status: " + display(session.getStatus()));
        page.paragraph("Generated at: " + date);
    }

    private String display(Object value) {
        return value == null ? "Not available" : value.toString();
    }

    private void addSummary(Layout page, ReportData data) throws IOException {
        page.startSection("1. Executive summary");
        page.paragraph(data.summary());
    }

    private void addTables(Layout page, ReportData data) throws IOException {
        page.startSection("2. Analysis tables");
        page.tableHeader();
        if (data.metrics().isEmpty()) {
            page.tableRow("Analysis metrics", "No results available");
        } else {
            for (ReportData.Metric metric : data.metrics()) {
                page.tableRow(metric.label(), metric.value());
            }
        }
    }

    private void addCommentsAppendix(Layout page, ReportData data) throws IOException {
        page.startSection("3. Comments appendix");
        if (data.anonymousComments().isEmpty()) {
            page.paragraph("No approved anonymous comments available.");
        } else {
            int number = 1;
            for (String comment : data.anonymousComments()) {
                page.paragraph("Comment " + number++ + ": " + comment);
            }
        }
    }

    private void addMethodologyNote(Layout page, ReportData data) throws IOException {
        page.startSection("4. Methodology note");
        // The analysis team supplies this note. The exporter does not invent methodology.
        page.paragraph(data.methodology());
    }

    /** Small private helper for writing text, wrapping lines and drawing tables. */
    private static final class Layout implements AutoCloseable {
        private static final float LEFT = 48, TOP = 790, BOTTOM = 58;
        private static final float WIDTH = 499, LABEL_WIDTH = 200;
        private static final float BODY = 11, LINE = 15, PAD = 8;
        private static final PDFont NORMAL = PDType1Font.HELVETICA;
        private static final PDFont BOLD = PDType1Font.HELVETICA_BOLD;
        private static final Color INK = new Color(23, 43, 59);
        private static final Color LIGHT = new Color(232, 240, 244);
        private final PDDocument pdf;
        private PDPageContentStream stream;
        private String section;
        private float y;

        Layout(PDDocument pdf) {
            this.pdf = pdf;
        }

        void startSection(String title) throws IOException {
            section = title;
            newPage(false);
        }

        private void newPage(boolean continued) throws IOException {
            close();
            PDPage page = new PDPage(PDRectangle.A4);
            pdf.addPage(page);
            stream = new PDPageContentStream(pdf, page);
            int pageNumber = pdf.getNumberOfPages();
            text(section + (continued ? " (continued)" : ""), BOLD, 19, LEFT, TOP);
            text("Company D  |  Student feedback  |  Page " + pageNumber,
                    NORMAL, 9, LEFT, 30);
            y = TOP - 40;
        }

        private void text(String value, PDFont font, float size, float x, float baseline)
                throws IOException {
            stream.beginText();
            stream.setNonStrokingColor(INK);
            stream.setFont(font, size);
            stream.newLineAtOffset(x, baseline);
            stream.showText(value);
            stream.endText();
        }

        // Standard PDF fonts support a limited character set.
        // Unsupported glyphs are visibly replaced with '?' rather than causing a crash.
        private String supported(String input, PDFont font) throws IOException {
            StringBuilder safe = new StringBuilder();
            for (int cp : input.codePoints().toArray()) {
                String glyph = new String(Character.toChars(cp));
                try {
                    font.getStringWidth(glyph);
                    safe.append(glyph);
                } catch (IllegalArgumentException ex) {
                    safe.append('?');
                }
            }
            return safe.toString();
        }

        private float width(String s, PDFont font, float size) throws IOException {
            return font.getStringWidth(s) * size / 1000f;
        }

        private List<String> wrap(String value, PDFont font, float size, float maxWidth)
                throws IOException {
            List<String> lines = new ArrayList<>();
            for (String block : value.replace("\r\n", "\n").replace('\r', '\n').split("\n", -1)) {
                String safe = supported(block.replace('\t', ' '), font);
                String line = "";
                for (String word : safe.trim().split("\\s+")) {
                    if (word.isEmpty()) continue;
                    String next = line.isEmpty() ? word : line + " " + word;
                    if (width(next, font, size) <= maxWidth) {
                        line = next;
                    } else {
                        if (!line.isEmpty()) lines.add(line);
                        line = "";
                        // Split a token if even one word is wider than the page/cell.
                        for (int cp : word.codePoints().toArray()) {
                            String glyph = new String(Character.toChars(cp));
                            if (!line.isEmpty() && width(line + glyph, font, size) > maxWidth) {
                                lines.add(line);
                                line = "";
                            }
                            line += glyph;
                        }
                    }
                }
                lines.add(line);
            }
            return lines;
        }

        void paragraph(String value) throws IOException {
            for (String line : wrap(value, NORMAL, BODY, WIDTH)) {
                if (y - LINE < BOTTOM) newPage(true);
                text(line, NORMAL, BODY, LEFT, y);
                y -= LINE;
            }
            y -= 10;
        }

        void tableHeader() throws IOException {
            float height = LINE + 2 * PAD;
            stream.setNonStrokingColor(LIGHT);
            stream.addRect(LEFT, y - height, WIDTH, height);
            stream.fill();
            border(y, height);
            text("Metric", BOLD, BODY, LEFT + PAD, y - PAD - BODY);
            text("Value", BOLD, BODY, LEFT + LABEL_WIDTH + PAD, y - PAD - BODY);
            y -= height;
        }

        private void border(float top, float height) throws IOException {
            stream.setStrokingColor(new Color(161, 179, 189));
            stream.setLineWidth(0.6f);
            stream.addRect(LEFT, top - height, WIDTH, height);
            stream.moveTo(LEFT + LABEL_WIDTH, top);
            stream.lineTo(LEFT + LABEL_WIDTH, top - height);
            stream.stroke();
        }

        void tableRow(String label, String value) throws IOException {
            List<String> left = wrap(label, NORMAL, BODY, LABEL_WIDTH - 2 * PAD);
            List<String> right = wrap(value, NORMAL, BODY, WIDTH - LABEL_WIDTH - 2 * PAD);
            int total = Math.max(left.size(), right.size());
            int offset = 0;
            while (offset < total) {
                int capacity = (int) ((y - BOTTOM - 2 * PAD) / LINE);
                if (capacity < 1) {
                    newPage(true);
                    tableHeader();
                    continue;
                }
                int count = Math.min(total - offset, capacity);
                float height = count * LINE + 2 * PAD;
                border(y, height);
                for (int i = 0; i < count; i++) {
                    float baseline = y - PAD - BODY - i * LINE;
                    int index = offset + i;
                    if (index < left.size())
                        text(left.get(index), NORMAL, BODY, LEFT + PAD, baseline);
                    if (index < right.size())
                        text(right.get(index), NORMAL, BODY,
                                LEFT + LABEL_WIDTH + PAD, baseline);
                }
                y -= height;
                offset += count;
            }
        }

        @Override
        public void close() throws IOException {
            if (stream != null) {
                PDPageContentStream closing = stream;
                stream = null;
                closing.close();
            }
        }
    }
}
