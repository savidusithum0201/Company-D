package com.companyd.feedback.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import javax.imageio.ImageIO;

public class ReportGenerator {

    private static final Font TITLE =
            new Font(Font.TIMES_ROMAN, 22, Font.BOLD);
    private static final Font HEADING =
            new Font(Font.TIMES_ROMAN, 16, Font.BOLD);
    private static final Font SUB =
            new Font(Font.TIMES_ROMAN, 12, Font.BOLD);
    private static final Font BODY =
            new Font(Font.TIMES_ROMAN, 11);
    private static final Font SMALL =
            new Font(Font.TIMES_ROMAN, 9);

    public static void main(String[] args) throws Exception {
        new File("target").mkdirs();

        Document doc = new Document(PageSize.A4, 50, 50, 45, 45);

        PdfWriter.getInstance(doc, new FileOutputStream(
                "target/Student_Feedback_Project_Report.pdf"));

        doc.open();

        // COVER PAGE
        Paragraph title = new Paragraph(
                "ANONYMOUS STUDENT FEEDBACK SYSTEM", TITLE);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingBefore(100);
        title.setSpacingAfter(25);
        doc.add(title);

        for (String line : new String[]{
                "EC2493 - OBJECT ORIENTED PROGRAMMING",
                "SEMESTER PROJECT REPORT",
                "Company: Company D",
                "Project: Development of an Anonymous Student Feedback System",
                "Faculty: Faculty of Engineering, SLIIT",
                "Submission Date: 20th December 2026"
        }) {
            Paragraph p = new Paragraph(line, SUB);
            p.setAlignment(Element.ALIGN_CENTER);
            p.setSpacingAfter(16);
            doc.add(p);
        }

        doc.newPage();

        // 1. EXECUTIVE SUMMARY
        section(doc, "1. Executive Summary",
                "The Anonymous Student Feedback System is developed to digitize "
                + "student feedback collection and reporting within the Faculty "
                + "of Engineering. It aims to collect anonymous responses, analyse "
                + "feedback and prepare reports for academic staff.\n\n"
                + "The project applies object-oriented programming principles "
                + "using Java, focusing on efficiency, reliability and confidentiality.");

        // 2. INTRODUCTION
        section(doc, "2. Introduction",
                "Student feedback helps evaluate academic modules and teaching "
                + "methods. Traditional collection and manual analysis can take "
                + "considerable time. This system simplifies feedback collection, "
                + "response management and report preparation.");

        // 3. PROJECT OBJECTIVES
        section(doc, "3. Project Objectives",
                "- Develop a digital student feedback system.\n"
                + "- Maintain student anonymity.\n"
                + "- Collect and store feedback responses.\n"
                + "- Analyse collected feedback.\n"
                + "- Generate structured feedback reports.\n"
                + "- Apply object-oriented programming concepts.");

        // 4. SYSTEM OVERVIEW
        section(doc, "4. System Overview",
                "Students can submit feedback, while authorized staff can manage "
                + "sessions and review reports. The main components are feedback "
                + "collection, question management, response storage, report "
                + "generation and administrative functions.");

        // 5. SYSTEM REQUIREMENTS
        heading(doc, "5. System Requirements");

        sub(doc, "5.1 Functional Requirements");
        body(doc, "- Student feedback submission.\n"
                + "- Question management.\n"
                + "- Feedback session management.\n"
                + "- Anonymous response storage.\n"
                + "- Feedback analysis and report generation.\n"
                + "- Report approval and email delivery.");

        sub(doc, "5.2 Non-Functional Requirements");
        body(doc, "- Security and confidentiality.\n"
                + "- System reliability.\n"
                + "- User-friendly interface.\n"
                + "- Maintainability.\n"
                + "- Data integrity.");

        // 6. SYSTEM DESIGN
        section(doc, "6. System Design",
                "The system collects feedback without requesting identifying "
                + "information. The Java implementation separates the feedback "
                + "form from the classes representing modules, sessions, answers "
                + "and responses. AnonymousFeedbackSystem manages the Swing "
                + "interface, validates submissions and processes answers.\n\n"
                + "Architecture diagram: Shows the interface, processing logic "
                + "and data models.\n"
                + "UML use case diagram: Describes module selection, semester "
                + "selection, answering questions and submission.\n"
                + "Class diagram: Shows attributes, methods and relationships.\n"
                + "Sequence diagrams: Show form creation, validation and submission.\n"
                + "Report workflow state diagram: Shows report generation stages.\n"
                + "Database schema: Describes proposed persistent storage.");

        // 7. OBJECT-ORIENTED PROGRAMMING CONCEPTS
        heading(doc, "7. Object-Oriented Programming Concepts");

        sub(doc, "7.1 Encapsulation");
        body(doc, "AnonymousFeedbackSystem declares frame, moduleBox, semesterBox, "
                + "rating1, rating2, choiceBox and commentArea as private fields. "
                + "Private methods createForm() and submitFeedback() control form "
                + "creation and submission. The nested data classes have fields "
                + "that are not private, so encapsulation is not consistent "
                + "across all classes.");

        sub(doc, "7.2 Inheritance");
        body(doc, "The system does not define inheritance between its own classes. "
                + "It uses inheritance through Java Swing. JPanel and JScrollPane "
                + "inherit from JComponent and help arrange the scrollable form.");

        sub(doc, "7.3 Polymorphism");
        body(doc, "mainPanel.add() accepts different Swing components, including "
                + "JLabel, JComboBox, JScrollPane and JButton, through the common "
                + "Component type. Module also overrides toString() to display "
                + "the module code and name.");

        sub(doc, "7.4 Abstraction");
        body(doc, "createForm() builds the interface, submitFeedback() validates "
                + "and processes answers, and createRatingBox() provides a "
                + "reusable way to create a rating box.");

        sub(doc, "7.5 Interfaces and Collections");
        body(doc, "FeedbackResponse stores answers in an ArrayList<Answer>. "
                + "addAnswer() adds each answer. A for-each loop in "
                + "submitFeedback() retrieves and prints the answers. ArrayList "
                + "implements List, but the field uses the concrete ArrayList type.");

        // 8. DESIGN PATTERNS
        heading(doc, "8. Design Patterns");

        sub(doc, "Pattern 1: Observer pattern (event-driven programming)");
        body(doc, "The submit button registers an action listener using "
                + "submitButton.addActionListener(e -> submitFeedback()). "
                + "The listener validates the form and processes the response.");

        sub(doc, "Pattern 2: Encapsulation");
        body(doc, "The main form keeps interface components in private fields "
                + "and uses createForm() and submitFeedback() to manage behavior.");

        sub(doc, "Pattern 3: Separation of concerns");
        body(doc, "Separate classes represent modules, sessions, answers and "
                + "responses. AnonymousFeedbackSystem manages the interface "
                + "and submission process.");

        // 9. DATABASE DESIGN
        heading(doc, "9. Database Design");

        body(doc, "The proposed database organizes modules, sessions, questions, "
                + "responses and answers into five related tables. It stores no "
                + "student identifiers. The current Java implementation stores "
                + "answers in an ArrayList and prints them to the console.");

        sub(doc, "9.1 Database Tables");
        String[] columns = {"Field", "Data type", "Constraint"};

        sub(doc, "Module");
        table(doc, columns, new String[][]{
                {"module_code", "VARCHAR(10)", "Primary key"},
                {"module_name", "VARCHAR(100)", "NOT NULL"}
        });

        sub(doc, "FeedbackSession");
        table(doc, columns, new String[][]{
                {"session_id", "VARCHAR(20)", "Primary key"},
                {"module_code", "VARCHAR(10)", "Foreign key: Module"},
                {"semester", "VARCHAR(20)", "NOT NULL"},
                {"open_date", "DATE", "NOT NULL"},
                {"close_date", "DATE", "NOT NULL"},
                {"status", "VARCHAR(10)", "SCHEDULED, OPEN or CLOSED"}
        });

        sub(doc, "Question");
        table(doc, columns, new String[][]{
                {"question_id", "VARCHAR(10)", "Primary key"},
                {"question_text", "VARCHAR(255)", "NOT NULL"},
                {"question_type", "VARCHAR(20)", "RATING, CHOICE or TEXT"}
        });

        table(doc, new String[]{"Question ID", "Question type", "Response format"},
                new String[][]{
                        {"Q1", "RATING", "Teaching rating, 1-5"},
                        {"Q2", "RATING", "Explanation of concepts, 1-5"},
                        {"Q3", "CHOICE", "Excellent, Good, Average or Poor"},
                        {"Q4", "TEXT", "Additional comments or suggestions"}
                });

        sub(doc, "FeedbackResponse");
        table(doc, columns, new String[][]{
                {"response_id", "VARCHAR(36)", "Primary key"},
                {"session_id", "VARCHAR(20)", "Foreign key: FeedbackSession"},
                {"response_date", "DATE", "NOT NULL"}
        });

        body(doc, "The Java implementation generates a random UUID for each "
                + "response. The proposed database uses it as the response "
                + "identifier rather than a student identifier.");

        sub(doc, "Answer");
        table(doc, columns, new String[][]{
                {"response_id", "VARCHAR(36)", "Foreign key: FeedbackResponse"},
                {"question_id", "VARCHAR(10)", "Foreign key: Question"},
                {"answer_value", "TEXT", "NOT NULL"}
        });

        body(doc, "The combination of response_id and question_id forms the "
                + "primary key, preventing duplicate answers to the same question.");

        sub(doc, "9.2 Entity Relationships");
        body(doc, "- Module to FeedbackSession (1:M)\n"
                + "- FeedbackSession to FeedbackResponse (1:M)\n"
                + "- FeedbackResponse to Answer (1:M)\n"
                + "- Question to Answer (1:M)\n\n"
                + "Answer connects feedback responses and questions.");

        sub(doc, "9.3 Database Schema");
        body(doc, "Module\n"
                + "  |-- FeedbackSession\n"
                + "        |-- FeedbackResponse\n"
                + "              |-- Answer -- Question");

        sub(doc, "9.4 Data Privacy");
        body(doc, "The proposed schema has no student identity table or foreign "
                + "key linking a response to a student. Responses can be grouped "
                + "by module, semester and session. Written comments may still "
                + "contain identifying information, so the form should remind "
                + "students not to enter personal details.");

        // 10. TESTING AND EVALUATION
        heading(doc, "10. Testing and Evaluation");

        body(doc, "Testing is performed to evaluate the correctness and reliability "
                + "of the developed system.\n\n"
                + "The test documentation should include the test plan, test cases, "
                + "expected results, actual results and code coverage information.");

        sub(doc, "Actual testing results");
        table(doc, new String[]{
                "Test Suite Class", "Package", "Primary Coverage Focus", "Result"
        }, new String[][]{
                {"AnalysisServiceTest", "...feedback.analysis",
                        "Session & section analysis", "PASS"},
                {"CommentAnalyzerTest", "...feedback.analysis",
                        "Sentiment & keyword summary", "PASS"},
                {"StatisticsTest", "...feedback.analysis",
                        "Mean, median, mode, std. dev.", "PASS"},
                {"DomainModelTest", "...feedback.model",
                        "Entities, OOP rules, validation", "PASS"},
                {"PasswordHasherTest", "...feedback.security",
                        "Salted password hashing", "PASS"},
                {"AccessCodeServiceTest", "...feedback.service",
                        "Single-use code generation", "PASS"},
                {"FeedbackServiceTest", "...feedback.service",
                        "Anonymous intake & duplicates", "PASS"},
                {"SessionServiceTest", "...feedback.service",
                        "Scheduling & session closing", "PASS"},
                {"ReportWorkflowTest", "...feedback.service",
                        "Generation, approval, audit log", "PASS"},
                {"EmailDeliveryServiceTest", "...feedback.service",
                        "Approval gate, retries, status", "PASS"},
                {"JsonObjectTest", "...feedback.web",
                        "JSON serialization utility", "PASS"}
        });

        // 11. TEAM ROLES AND RESPONSIBILITIES
        heading(doc, "11. Team Roles and Responsibilities");

        body(doc, "The project was developed through teamwork, with responsibilities "
                + "distributed among group members according to their assigned tasks.");

        sub(doc, "Group D1");

        table(doc, new String[]{"#", "ID", "Name", "Assigned task"}, new String[][]{
                {"1", "EN25300312", "Pahasarani P.R.N.",
                        "Coordinate UML design for Feedback Collection and User "
                        + "Management, allocate tasks, review the diagram and "
                        + "ensure consistency among classes and relationships."},
                {"2", "EN25300239", "Amarasinghe U.A.S.G.",
                        "Analyse requirements and design StaffUser attributes, "
                        + "methods and responsibilities."},
                {"3", "EN25300065", "Maria M.A.D.E.H.",
                        "Design Administrator and Dean classes, their inheritance "
                        + "from StaffUser, operations and permissions."},
                {"4", "EN25300074", "De Silva H.R.D.",
                        "Design AccessCode attributes, methods and relationships "
                        + "for anonymous feedback access."},
                {"5", "EN25100810", "Galabada G.L.S.T.",
                        "Design AccessCodeRepository and related service dependencies."},
                {"6", "EN25300120", "Edirisinghe E.M.A.I.S.",
                        "Design FeedbackSession attributes, methods and associations."},
                {"7", "EN25300147", "Jayathissa A.G.S.S.S.",
                        "Design SessionStatus and feedback session state transitions."},
                {"8", "EN25300152", "Geethanjalee H.K.",
                        "Design the base Question class and its common attributes "
                        + "and methods."},
                {"9", "EN25300338", "Gehara L.T.G.D.",
                        "Design TextQuestion, RatingQuestion and MultipleChoiceQuestion "
                        + "and their inheritance relationships."},
                {"10", "EN25300339", "Senarathna Y.W.K.T.A.",
                        "Design FeedbackResponse, Answer and repository classes, "
                        + "define multiplicities and associations, and verify "
                        + "the Group D1 UML section."}
        });

        sub(doc, "Group D2");

        table(doc, new String[]{"#", "ID", "Name", "Assigned task"},
                new String[][]{
                {"1", "EN25300307", "Sithum K.M.S.",
                        "G12 Admin Panel (part 1): Manage modules, LICs "
                        + "(with email), semesters and feedback sessions. "
                        + "Enter enrolment counts, schedule opening and closing, "
                        + "and close sessions manually. Classes: Administrator "
                        + "(createSession, closeSession), Module, "
                        + "FeedbackSession, SessionStatus."},

                {"2", "EN25300145", "Dilshan M.P.",
                        "G12 Admin Panel (part 2): Manage question sets "
                        + "(add, edit, deactivate) and assign them to sessions "
                        + "(manageQuestions). Provide access code batch "
                        + "generation UI and QR codes. View email delivery "
                        + "status and alerts (EmailDelivery)."},

                {"3", "EN25300149", "Rathnayake R.M.S.N.",
                        "G13 Analysis Engine (part 1): Implement "
                        + "AnalysisStrategy for rating and multiple-choice "
                        + "questions. QuestionStatistics: count, mean, median, "
                        + "mode, standard deviation and distribution. "
                        + "AnalysisResult: section and overall scores, "
                        + "response rate."},

                {"4", "EN25300153", "Umanga S.A.S.",
                        "G13 Analysis Engine (part 2): FeedbackAnalysisService "
                        + "runs strategies for a session. Analyse comments "
                        + "using a word list, keyword frequency and "
                        + "positive/negative/neutral tagging (commentSummary). "
                        + "Identify the top 3 strengths and improvements; "
                        + "apply a minimum-response threshold."},

                {"5", "EN25300306", "Nethumina A.A.S.",
                        "G22 Report Generation (part 1): ReportGenerator "
                        + "interface and PdfReportGenerator. Cover, summary, "
                        + "tables, comments appendix and methodology note. "
                        + "Optional HTML exporter."},

                {"6", "EN25300162", "Pathirana M.P.J.N.",
                        "G22 Report Generation (part 2): At least two "
                        + "JFreeChart charts. Report class: filePath, report "
                        + "file naming and drive storage. Report layout "
                        + "and design."},

                {"7", "EN25300033", "Bandara H.M.M.N.",
                        "G23 Approval and Security (part 1): StaffUser login, "
                        + "roles and salted password hashing. Dean review "
                        + "portal: report list, approval checkbox and rejection "
                        + "comment (approveReport, rejectReport). "
                        + "AuthenticationException."},

                {"8", "EN25300042", "Nayanananda W.M.P.K.",
                        "G23 Approval and Security (part 2): ReportStatus flow "
                        + "(submitForApproval, approve, reject) and Approval "
                        + "class. AuditLogEntry without student data. "
                        + "Rejected reports return to Administrator; LIC "
                        + "read-only access; ReportNotApprovedException."},

                {"9", "EN25300159", "Tharana M.N.",
                        "G46 Email and QA (part 1): NotificationService and "
                        + "EmailNotificationService (Jakarta Mail, Mailtrap), "
                        + "retries. EmailDelivery and DeliveryStatus "
                        + "(SENT, FAILED, RETRYING), EmailDeliveryException. "
                        + "Send only after approval."},

                {"10", "EN25300139", "Munasinghe R.S.",
                        "G46 Email and QA (part 2): Test plan and test document, "
                        + "integration tests. Sample data script (30+ responses). "
                        + "Demo video and user manual compilation."}
        });

        // 12. DEVELOPMENT PROCESS
        section(doc, "12. Development Process",
                "The development process involved requirements analysis, system "
                + "design, implementation, testing and documentation.");

        body(doc, "Supporting documents:\n"
                + "Sprint Report-2.pdf\n"
                + "Sprint Report-3.pdf\n"
                + "progress report.pdf");

        // 13. FEEDBACK ANALYSIS
        heading(doc, "13. Feedback Analysis");

        body(doc, "The pie chart below illustrates the distribution of feedback "
                + "by response category. The displayed counts are example data, "
                + "not verified student feedback results.");

        // 14. FEEDBACK PIE CHART
        heading(doc, "14. Feedback Pie Chart");
        addPieChart(doc);

        // 15. CHALLENGES ENCOUNTERED
        heading(doc, "15. Challenges Encountered");

        body(doc, "The team encountered technical and organizational challenges "
                + "in understanding OOP relationships, integrating components, "
                + "managing data and meeting assignment requirements.");

        sub(doc, "1. Managing feedback data");
        body(doc, "FeedbackResponse uses an ArrayList<Answer> to store multiple "
                + "answers. addAnswer() adds each answer to the list.");

        sub(doc, "2. Validating the feedback form");
        body(doc, "submitFeedback() checks whether the multiple-choice question "
                + "has been answered. If not, it displays a warning and stops submission.");

        sub(doc, "3. Managing feedback sessions");
        body(doc, "isOpen() checks the session status. If the session is closed, "
                + "the system displays a message and stops submission.");

        sub(doc, "4. Preparing the form for the next submission");
        body(doc, "After submission, the system resets the rating and multiple-choice "
                + "boxes and clears the comment area.");

        // 16. CONCLUSION
        section(doc, "16. Conclusion",
                "The project provides an opportunity to apply object-oriented "
                + "programming principles to a practical software development "
                + "problem. The final outcome and achieved functionality should "
                + "be evaluated against the project assignment requirements.");

        // 17. REFERENCES
        section(doc, "17. References",
                "1. EC2493 Object Oriented Programming - Semester Project "
                + "Specification, 2026.\n"
                + "2. OpenPDF documentation.\n"
                + "3. Java documentation.");

        doc.close();
        System.out.println("PDF generated successfully!");
    }

    private static void heading(Document doc, String text)
            throws DocumentException {
        Paragraph p = new Paragraph(text, HEADING);
        p.setSpacingBefore(14);
        p.setSpacingAfter(7);
        p.setKeepTogether(true);
        doc.add(p);
    }

    private static void sub(Document doc, String text)
            throws DocumentException {
        Paragraph p = new Paragraph(text, SUB);
        p.setSpacingBefore(8);
        p.setSpacingAfter(4);
        doc.add(p);
    }

    private static void body(Document doc, String text)
            throws DocumentException {
        Paragraph p = new Paragraph(text, BODY);
        p.setLeading(14);
        p.setSpacingAfter(7);
        doc.add(p);
    }

    private static void section(Document doc, String title, String text)
            throws DocumentException {
        heading(doc, title);
        body(doc, text);
    }

    private static void table(Document doc, String[] headers, String[][] rows)
            throws DocumentException {
        PdfPTable t = new PdfPTable(headers.length);
        t.setWidthPercentage(100);
        t.setSpacingAfter(10);
        t.setHeaderRows(1);

        // Give the task description more space in the team tables.
        if (headers.length == 4 && headers[3].equals("Assigned task")) {
            t.setWidths(new float[]{0.5f, 1.3f, 1.6f, 3.6f});
        }

        for (String h : headers) {
            PdfPCell c = new PdfPCell(new Phrase(h, SUB));
            c.setBackgroundColor(Color.LIGHT_GRAY);
            c.setPadding(5);
            t.addCell(c);
        }

        for (String[] row : rows) {
            for (String value : row) {
                PdfPCell c = new PdfPCell(new Phrase(value, SMALL));
                c.setPadding(5);
                t.addCell(c);
            }
        }

        doc.add(t);
    }

    // Create the pie chart in memory and embed it in the PDF.
    private static void addPieChart(Document doc) throws Exception {

        // Example values only. Replace with verified feedback counts.
        int[] counts = {65, 27, 8};
        String[] labels = {"Positive", "Neutral", "Negative"};
        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN};

        int total = 0;
        for (int count : counts) {
            if (count < 0) {
                throw new IllegalArgumentException(
                        "Feedback counts cannot be negative.");
            }
            total += count;
        }

        if (total == 0) {
            body(doc, "No feedback responses are available for the chart.");
            return;
        }

        int width = 1000;
        int height = 600;

        BufferedImage chart = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = chart.createGraphics();

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // White background.
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        // Chart title.
        g.setColor(Color.BLACK);
        g.setFont(new java.awt.Font(
                "Serif", java.awt.Font.BOLD, 32));

        String chartTitle = "Feedback Distribution";
        int titleWidth = g.getFontMetrics().stringWidth(chartTitle);
        g.drawString(chartTitle, (width - titleWidth) / 2, 50);

        // Pie chart position and size.
        int pieX = 65;
        int pieY = 105;
        int diameter = 400;

        double startAngle = 90.0;
        double cumulativeAngle = 0.0;

        for (int i = 0; i < counts.length; i++) {
            cumulativeAngle += 360.0 * counts[i] / total;

            int start = (int) Math.round(startAngle);
            int end = (int) Math.round(90.0 + cumulativeAngle);
            int arc = end - start;

            g.setColor(colors[i]);
            g.fillArc(pieX, pieY, diameter, diameter, start, arc);

            startAngle = 90.0 + cumulativeAngle;
        }

        // Draw the outer border.
        g.setColor(Color.BLACK);
        g.drawOval(pieX, pieY, diameter, diameter);

        // Legend with category, count and percentage.
        g.setFont(new java.awt.Font(
                "SansSerif", java.awt.Font.PLAIN, 24));

        int legendX = 520;
        int legendY = 210;

        for (int i = 0; i < counts.length; i++) {
            int y = legendY + i * 65;

            g.setColor(colors[i]);
            g.fillRect(legendX, y, 30, 30);

            g.setColor(Color.BLACK);
            g.drawRect(legendX, y, 30, 30);

            double percentage = 100.0 * counts[i] / total;

            String legendText = String.format(
                    java.util.Locale.US,
                    "%s: %d (%.1f%%)",
                    labels[i], counts[i], percentage);

            g.drawString(legendText, legendX + 45, y + 24);
        }

        g.setFont(new java.awt.Font(
                "SansSerif", java.awt.Font.BOLD, 22));
        g.drawString("Total responses: " + total, legendX, 445);

        g.dispose();

        // Convert the chart to PNG and embed it in the PDF.
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ImageIO.write(chart, "png", output);

        Image pieChart = Image.getInstance(output.toByteArray());
        pieChart.scaleToFit(450, 300);
        pieChart.setAlignment(Element.ALIGN_CENTER);
        pieChart.setSpacingBefore(10);
        pieChart.setSpacingAfter(15);

        doc.add(pieChart);

        Paragraph caption = new Paragraph(
                "Figure 1: Feedback distribution (example data)", SMALL);
        caption.setAlignment(Element.ALIGN_CENTER);
        caption.setSpacingAfter(10);
        doc.add(caption);
    }
}
