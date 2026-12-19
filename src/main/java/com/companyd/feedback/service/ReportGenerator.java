package report;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReportGenerator {

    private static final Font TITLE =
            new Font(Font.HELVETICA, 22, Font.BOLD);

    private static final Font HEADING =
            new Font(Font.TIMES_ROMAN, 16, Font.BOLD);

    private static final Font SUBHEADING =
            new Font(Font.TIMES_ROMAN, 13, Font.BOLD);

    private static final Font BODY =
            new Font(Font.TIMES_ROMAN, 11, Font.NORMAL);

    private static final Font TABLE_FONT =
            new Font(Font.TIMES_ROMAN, 9, Font.NORMAL);

    private static final Font TABLE_HEADER =
            new Font(Font.TIMES_ROMAN, 10, Font.BOLD);

    public static void main(String[] args) {

        try {

            File directory = new File("target");
            directory.mkdirs();

            Document document = new Document(
                    PageSize.A4, 50, 50, 45, 45);

            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(
                            "target/Student_Feedback_Project_Report.pdf"
                    )
            );

            document.open();

            addCoverPage(document);

            addExecutiveSummary(document);
            addIntroduction(document);
            addObjectives(document);
            addSystemOverview(document);
            addRequirements(document);
            addSystemDesign(document);
            addOOPConcepts(document);
            addDesignPatterns(document);
            addDatabaseDesign(document);
            addTesting(document);
            addTeamResponsibilities(document);
            addDevelopmentProcess(document);
            addFeedbackPieChart(document);
            addChallenges(document);
            addConclusion(document);
            addReferences(document);

            document.close();

            System.out.println(
                    "PDF generated successfully!"
            );

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    // =====================================
    // COMMON METHODS
    // =====================================

    private static void addHeading(
            Document doc, String text)
            throws DocumentException {

        Paragraph p = new Paragraph(text, HEADING);
        p.setSpacingBefore(16);
        p.setSpacingAfter(8);
        doc.add(p);
    }

    private static void addSubheading(
            Document doc, String text)
            throws DocumentException {

        Paragraph p = new Paragraph(text, SUBHEADING);
        p.setSpacingBefore(10);
        p.setSpacingAfter(5);
        doc.add(p);
    }

    private static void addParagraph(
            Document doc, String text)
            throws DocumentException {

        Paragraph p = new Paragraph(text, BODY);
        p.setLeading(15);
        p.setSpacingAfter(7);
        doc.add(p);
    }

    private static void addBullets(
            Document doc, String... items)
            throws DocumentException {

        for (String item : items) {
            Paragraph p = new Paragraph(
                    "- " + item, BODY);
            p.setIndentationLeft(15);
            doc.add(p);
        }

        doc.add(Chunk.NEWLINE);
    }

    private static void addTable(
            Document doc,
            String[] headers,
            String[][] rows)
            throws DocumentException {

        PdfPTable table = new PdfPTable(headers.length);
        table.setWidthPercentage(100);
        table.setSpacingBefore(5);
        table.setSpacingAfter(12);
        table.setHeaderRows(1);

        for (String header : headers) {

            PdfPCell cell = new PdfPCell(
                    new Phrase(header, TABLE_HEADER));

            cell.setPadding(5);
            cell.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(cell);
        }

        for (String[] row : rows) {

            for (String value : row) {

                PdfPCell cell = new PdfPCell(
                        new Phrase(value, TABLE_FONT));

                cell.setPadding(5);
                table.addCell(cell);
            }
        }

        doc.add(table);
    }

    // =====================================
    // COVER PAGE
    // =====================================

    private static void addCoverPage(Document doc)
            throws DocumentException {

        Paragraph title = new Paragraph(
                "ANONYMOUS STUDENT FEEDBACK SYSTEM",
                TITLE);

        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingBefore(100);
        title.setSpacingAfter(30);
        doc.add(title);

        String[] details = {
                "EC2493 - OBJECT ORIENTED PROGRAMMING",
                "SEMESTER PROJECT REPORT",
                "Company: Company D",
                "Project: Development of an Anonymous Student Feedback System",
                "Faculty: Faculty of Engineering, SLIIT",
                "Semester: 2026",
                "Submission Date: 18 December 2026"
        };

        for (String text : details) {

            Paragraph p = new Paragraph(text, SUBHEADING);
            p.setAlignment(Element.ALIGN_CENTER);
            p.setSpacingAfter(18);
            doc.add(p);
        }

        doc.newPage();
    }

    // =====================================
    // 1. EXECUTIVE SUMMARY
    // =====================================

    private static void addExecutiveSummary(Document doc)
            throws DocumentException {

        addHeading(doc, "1. Executive Summary");

        addParagraph(doc,
                "The Anonymous Student Feedback System is developed "
                + "to digitize the student feedback collection and "
                + "reporting process within the Faculty of Engineering. "
                + "The system aims to provide an efficient method for "
                + "collecting anonymous student responses, analysing "
                + "feedback and preparing reports for academic staff.");

        addParagraph(doc,
                "The project applies object-oriented programming "
                + "principles using Java. It focuses on improving "
                + "the efficiency, reliability and confidentiality "
                + "of the feedback process.");
    }

    // =====================================
    // 2. INTRODUCTION
    // =====================================

    private static void addIntroduction(Document doc)
            throws DocumentException {

        addHeading(doc, "2. Introduction");

        addParagraph(doc,
                "Student feedback is an important part of evaluating "
                + "the quality of academic modules and teaching methods. "
                + "Traditional feedback collection and manual analysis "
                + "can require considerable time and effort.");

        addParagraph(doc,
                "This project introduces an Anonymous Student Feedback "
                + "System designed to simplify feedback collection, "
                + "response management and report preparation.");
    }

    // =====================================
    // 3. PROJECT OBJECTIVES
    // =====================================

    private static void addObjectives(Document doc)
            throws DocumentException {

        addHeading(doc, "3. Project Objectives");

        addBullets(doc,
                "To develop a digital student feedback system.",
                "To maintain student anonymity.",
                "To collect and store feedback responses.",
                "To analyse collected feedback.",
                "To generate structured feedback reports.",
                "To apply object-oriented programming concepts.");
    }

    // =====================================
    // 4. SYSTEM OVERVIEW
    // =====================================

    private static void addSystemOverview(Document doc)
            throws DocumentException {

        addHeading(doc, "4. System Overview");

        addParagraph(doc,
                "The proposed system provides facilities for students "
                + "to submit feedback and allows authorized staff to "
                + "manage feedback sessions and review reports.");

        addParagraph(doc,
                "The main system components include feedback collection, "
                + "question management, response storage, report "
                + "generation and administrative functions.");
    }

    // =====================================
    // 5. SYSTEM REQUIREMENTS
    // =====================================

    private static void addRequirements(Document doc)
            throws DocumentException {

        addHeading(doc, "5. System Requirements");

        addSubheading(doc, "5.1 Functional Requirements");

        addBullets(doc,
                "Student feedback submission.",
                "Question management.",
                "Feedback session management.",
                "Anonymous response storage.",
                "Feedback analysis and report generation.",
                "Report approval and email delivery.");

        addSubheading(doc, "5.2 Non-Functional Requirements");

        addBullets(doc,
                "Security and confidentiality.",
                "System reliability.",
                "User-friendly interface.",
                "Maintainability.",
                "Data integrity.");
    }

    // =====================================
    // 6. SYSTEM DESIGN
    // =====================================

    private static void addSystemDesign(Document doc)
            throws DocumentException {

        addHeading(doc, "6. System Design");

        addParagraph(doc,
                "The Anonymous Student Feedback System is designed "
                + "to collect student feedback without requesting "
                + "identifying information. The Java implementation "
                + "separates the feedback form from the classes that "
                + "represent modules, feedback sessions, answers and "
                + "responses. The AnonymousFeedbackSystem class manages "
                + "the Swing interface, validates submissions and "
                + "processes the answers.");

        addParagraph(doc,
                "The system design is documented through the "
                + "following diagrams:");

        addBullets(doc,
                "Architecture diagram: Shows how the user interface "
                + "interacts with the feedback-processing logic "
                + "and data models.",

                "UML use case diagram: Describes how students select "
                + "a module and semester, answer questions and "
                + "submit feedback.",

                "Class diagram: Shows the structure of the system, "
                + "including attributes, methods and relationships.",

                "Sequence diagrams: Illustrate the order of "
                + "interactions during form creation, validation "
                + "and feedback submission.",

                "Report workflow state diagram: Shows the stages "
                + "of report generation and transitions.",

                "Database schema: Describes how modules, sessions, "
                + "responses and answers would be organized for "
                + "persistent storage.");
    }

    // =====================================
    // 7. OOP CONCEPTS
    // =====================================

    private static void addOOPConcepts(Document doc)
            throws DocumentException {

        addHeading(doc,
                "7. Object-Oriented Programming Concepts");

        addSubheading(doc, "7.1 Encapsulation");

        addParagraph(doc,
                "The AnonymousFeedbackSystem class declares its "
                + "graphical user interface components as private "
                + "fields. These include frame, moduleBox, semesterBox, "
                + "rating1, rating2, choiceBox, and commentArea. "
                + "The private methods createForm() and submitFeedback() "
                + "control how the form is created and submitted.");

        addParagraph(doc,
                "The nested classes Module, FeedbackSession, Answer, "
                + "and FeedbackResponse have fields that are not "
                + "declared private. Encapsulation is therefore "
                + "applied to the main form, but not consistently "
                + "across the data classes.");

        addSubheading(doc, "7.2 Inheritance");

        addParagraph(doc,
                "The system does not define a parent-child relationship "
                + "between its own classes. However, it uses inheritance "
                + "through Java's Swing library. For example, JPanel "
                + "and JScrollPane inherit from JComponent.");

        addSubheading(doc, "7.3 Polymorphism");

        addParagraph(doc,
                "Polymorphism is demonstrated when the form adds "
                + "different Swing components to the same panel. "
                + "The mainPanel.add() method accepts a JLabel, "
                + "a JComboBox, a JScrollPane, or a JButton.");

        addParagraph(doc,
                "The Module class also overrides the toString() "
                + "method to display the module code and name "
                + "in the module selection box.");

        addSubheading(doc, "7.4 Abstraction");

        addParagraph(doc,
                "The system separates the main operations into "
                + "methods with specific responsibilities. The "
                + "createForm() method builds the interface, while "
                + "submitFeedback() validates the form and processes "
                + "the answers. The createRatingBox() method provides "
                + "a reusable way to create a rating box.");

        addSubheading(doc, "7.5 Interfaces and Collections");

        addParagraph(doc,
                "The FeedbackResponse class uses an ArrayList<Answer> "
                + "to store the answers submitted by the student. "
                + "The addAnswer() method adds each answer to the list.");

        addParagraph(doc,
                "ArrayList implements Java's List interface. "
                + "In this implementation, the field is declared "
                + "using the concrete ArrayList type rather than "
                + "the List interface.");
    }

    // =====================================
    // 8. DESIGN PATTERNS
    // =====================================

    private static void addDesignPatterns(Document doc)
            throws DocumentException {

        addHeading(doc, "8. Design Patterns");

        addSubheading(doc,
                "Pattern 1: Observer Pattern");

        addParagraph(doc,
                "The system uses Java Swing's event-listener "
                + "mechanism to respond to user actions. The submit "
                + "button registers an action listener using "
                + "submitButton.addActionListener(e -> submitFeedback()).");

        addSubheading(doc, "Pattern 2: Encapsulation");

        addParagraph(doc,
                "The main form keeps its interface components "
                + "in private fields and uses methods such as "
                + "createForm() and submitFeedback() to manage "
                + "form behavior.");

        addSubheading(doc,
                "Pattern 3: Separation of Concerns");

        addParagraph(doc,
                "The system uses separate classes for modules, "
                + "feedback sessions, answers, and feedback responses. "
                + "The AnonymousFeedbackSystem class manages the "
                + "user interface and submission process.");
    }

    // =====================================
    // 9. DATABASE DESIGN
    // =====================================

    private static void addDatabaseDesign(Document doc)
            throws DocumentException {

        addHeading(doc, "9. Database Design");

        addParagraph(doc,
                "The proposed database design organizes modules, "
                + "feedback sessions, questions, responses and answers "
                + "into five related tables. Each response belongs "
                + "to a feedback session, and each answer links a "
                + "response to a question.");

        addParagraph(doc,
                "The database does not store student names, "
                + "registration numbers or other student identifiers. "
                + "The current Java implementation stores answers "
                + "in an ArrayList and prints them to the console. "
                + "The following schema describes the proposed "
                + "database for persistent storage.");

        addSubheading(doc, "9.1 Database Tables");

        String[] headers = {
                "Field", "Data type", "Constraint"
        };

        addSubheading(doc, "Module");

        addTable(doc, headers, new String[][]{
                {"module_code", "VARCHAR(10)", "Primary key"},
                {"module_name", "VARCHAR(100)", "NOT NULL"}
        });

        addSubheading(doc, "FeedbackSession");

        addTable(doc, headers, new String[][]{
                {"session_id", "VARCHAR(20)", "Primary key"},
                {"module_code", "VARCHAR(10)", "Foreign key -> Module"},
                {"semester", "VARCHAR(20)", "NOT NULL"},
                {"open_date", "DATE", "NOT NULL"},
                {"close_date", "DATE", "NOT NULL"},
                {"status", "VARCHAR(10)", "SCHEDULED, OPEN or CLOSED"}
        });

        addSubheading(doc, "Question");

        addTable(doc, headers, new String[][]{
                {"question_id", "VARCHAR(10)", "Primary key"},
                {"question_text", "VARCHAR(255)", "NOT NULL"},
                {"question_type", "VARCHAR(20)", "RATING, CHOICE or TEXT"}
        });

        addParagraph(doc,
                "The four questions in the Java form correspond "
                + "to the following records:");

        addTable(doc,
                new String[]{
                        "Question ID", "Question type", "Response format"
                },
                new String[][]{
                        {"Q1", "RATING", "Teaching rating, 1-5"},
                        {"Q2", "RATING", "Explanation of concepts, 1-5"},
                        {"Q3", "CHOICE", "Excellent, Good, Average or Poor"},
                        {"Q4", "TEXT", "Additional comments or suggestions"}
                });

        addSubheading(doc, "FeedbackResponse");

        addTable(doc, headers, new String[][]{
                {"response_id", "VARCHAR(36)", "Primary key"},
                {"session_id", "VARCHAR(20)", "Foreign key -> FeedbackSession"},
                {"response_date", "DATE", "NOT NULL"}
        });

        addParagraph(doc,
                "The Java implementation generates a random UUID "
                + "for each response. The proposed database uses "
                + "this UUID as the response identifier rather "
                + "than a student identifier.");

        addSubheading(doc, "Answer");

        addTable(doc, headers, new String[][]{
                {"response_id", "VARCHAR(36)", "Foreign key -> FeedbackResponse"},
                {"question_id", "VARCHAR(10)", "Foreign key -> Question"},
                {"answer_value", "TEXT", "NOT NULL"}
        });

        addParagraph(doc,
                "The combination of response_id and question_id "
                + "forms the primary key. This prevents the same "
                + "question from being stored more than once for "
                + "a single response.");

        addSubheading(doc, "9.2 Entity Relationships");

        addBullets(doc,
                "Module to FeedbackSession (1:M).",
                "FeedbackSession to FeedbackResponse (1:M).",
                "FeedbackResponse to Answer (1:M).",
                "Question to Answer (1:M).");

        addSubheading(doc, "9.3 Database Schema");

        addParagraph(doc,
                "Module\n"
                + "    |-- FeedbackSession\n"
                + "           |-- FeedbackResponse\n"
                + "                  |-- Answer -- Question");

        addSubheading(doc, "9.4 Data Privacy");

        addParagraph(doc,
                "The proposed schema contains no student identity "
                + "table or foreign key linking a response to a "
                + "student. Responses can be grouped by module, "
                + "semester and session for reporting. Written "
                + "comments may still contain identifying information "
                + "if students choose to include it, so the form "
                + "should remind students not to enter personal details.");
    }

    // =====================================
    // 10. TESTING
    // =====================================

    private static void addTesting(Document doc)
            throws DocumentException {

        addHeading(doc, "10. Testing and Evaluation");

        addParagraph(doc,
                "Testing is performed to evaluate the correctness "
                + "and reliability of the developed system.");

        addParagraph(doc,
                "The test documentation should include the test "
                + "plan, test cases, expected results, actual results "
                + "and code coverage information.");

        addParagraph(doc,
                "Actual testing results: [Insert verified results].");
    }

    // =====================================
    // 11. TEAM RESPONSIBILITIES
    // =====================================

    private static void addTeamResponsibilities(Document doc)
            throws DocumentException {

        addHeading(doc, "11. Team Roles and Responsibilities");

        addParagraph(doc,
                "The project was developed through teamwork, "
                + "with responsibilities distributed among group "
                + "members according to their assigned tasks.");

        addTable(doc,
                new String[]{
                        "#", "ID", "Name", "Assigned task"
                },
                new String[][]{

                        {"1", "EN25300312", "Pahasarani P.R.N.",
                                "Coordinate UML design activities, allocate "
                                + "tasks, review the completed diagram and "
                                + "ensure consistency among classes."},

                        {"2", "EN25300239", "Amarasinghe U.A.S.G.",
                                "Analyze requirements and design the "
                                + "StaffUser class."},

                        {"3", "EN25300065", "Maria M.A.D.E.H.",
                                "Design Administrator and Dean classes "
                                + "and their inheritance relationships."},

                        {"4", "EN25300074", "De Silva H.R.D.",
                                "Design the AccessCode class."},

                        {"5", "EN25100810", "Galabada G.L.S.T.",
                                "Design AccessCodeRepository and related "
                                + "service components."},

                        {"6", "EN25300120", "Edirisinghe E.M.A.I.S.",
                                "Design FeedbackSession attributes, "
                                + "methods and associations."},

                        {"7", "EN25300147", "Jayathissa A.G.S.S.S.",
                                "Design the SessionStatus enumeration "
                                + "and session workflow."},

                        {"8", "EN25300152", "Geethanjalee H.K.",
                                "Design the base Question class."},

                        {"9", "EN25300338", "Gehara L.T.G.D.",
                                "Design TextQuestion, RatingQuestion "
                                + "and MultipleChoiceQuestion classes."},

                        {"10", "EN25300339", "Senarathna Y.W.K.T.A.",
                                "Design FeedbackResponse, Answer and "
                                + "related repository classes."}
                });
    }

    // =====================================
    // 12. DEVELOPMENT PROCESS
    // =====================================

    private static void addDevelopmentProcess(Document doc)
            throws Exception {

        addHeading(doc, "12. Development Process");

        addParagraph(doc,
                "The development process involved requirements "
                + "analysis, system design, implementation, "
                + "testing and documentation.");

        addSubheading(doc, "Supporting Documents");

        addParagraph(doc,
                "Sprint Report-2.pdf");

        addParagraph(doc,
                "Sprint Report-3.pdf");

        addParagraph(doc,
                "progress report.pdf");
    }

    // =====================================
    // 14. FEEDBACK PIE CHART
    // =====================================

    private static void addFeedbackPieChart(Document doc)
            throws Exception {

        addHeading(doc, "14. Feedback Pie Chart");

        ChartGenerator chartGenerator = new ChartGenerator();

        byte[] pieChartData =
                chartGenerator.generateFeedbackPieChart();

        Image pieChart = Image.getInstance(pieChartData);

        pieChart.scaleToFit(450, 300);
        pieChart.setAlignment(Element.ALIGN_CENTER);

        doc.add(pieChart);
    }

    // =====================================
    // 15. CHALLENGES
    // =====================================

    private static void addChallenges(Document doc)
            throws DocumentException {

        addHeading(doc, "15. Challenges Encountered");

        addParagraph(doc,
                "During development, the team encountered technical "
                + "and organizational challenges. These included "
                + "understanding object-oriented relationships, "
                + "integrating different system components, managing "
                + "data and ensuring that the system meets the "
                + "assignment requirements.");

        addSubheading(doc, "1. Managing feedback data");

        addParagraph(doc,
                "The system needed to store multiple answers within "
                + "a single feedback response. This was addressed "
                + "by using an ArrayList<Answer> in the FeedbackResponse "
                + "class. The addAnswer() method adds each answer "
                + "to the list.");

        addSubheading(doc, "2. Validating the feedback form");

        addParagraph(doc,
                "Students could submit the form without answering "
                + "the multiple-choice question. To prevent this, "
                + "the submitFeedback() method checks whether an "
                + "answer has been selected. If not, the system "
                + "displays a warning and stops the submission.");

        addSubheading(doc, "3. Managing feedback sessions");

        addParagraph(doc,
                "The system needed to check whether a feedback "
                + "session was open before processing a response. "
                + "The isOpen() method checks the session status. "
                + "If the session is closed, the system displays "
                + "a message and stops the submission.");

        addSubheading(doc,
                "4. Preparing the form for the next submission");

        addParagraph(doc,
                "Previously entered answers needed to be cleared "
                + "after submission. The system resets the rating "
                + "boxes and multiple-choice box and clears the "
                + "comment area.");
    }

    // =====================================
    // 16. CONCLUSION
    // =====================================

    private static void addConclusion(Document doc)
            throws DocumentException {

        addHeading(doc, "16. Conclusion");

        addParagraph(doc,
                "The Anonymous Student Feedback System project "
                + "provides an opportunity to apply object-oriented "
                + "programming principles to a practical software "
                + "development problem.");

        addParagraph(doc,
                "The final outcome and achieved functionality "
                + "should be evaluated against the requirements "
                + "specified in the project assignment.");
    }

    // =====================================
    // 17. REFERENCES
    // =====================================

    private static void addReferences(Document doc)
            throws DocumentException {

        addHeading(doc, "17. References");

        addParagraph(doc,
                "1. EC2493 Object Oriented Programming - "
                + "Semester Project Specification, 2026.");

        addParagraph(doc, "2. OpenPDF documentation.");

        addParagraph(doc, "3. Java documentation.");
    }
}
