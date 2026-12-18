package com.companyd.feedback;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.FileOutputStream;
import com.lowagie.text.Image;

public class ReportGenerator {

    private static final Font TITLE_FONT =
            new Font(Font.HELVETICA, 22, Font.BOLD);

    private static final Font HEADING_FONT =
            new Font(Font.HELVETICA, 14, Font.BOLD);

    private static final Font NORMAL_FONT =
            new Font(Font.HELVETICA, 10, Font.NORMAL);

    public static void main(String[] args) {
        generateReport();
    }

    public static void generateReport() {

        try {

            Document document = new Document(PageSize.A4, 45, 45, 50, 50);

            PdfWriter.getInstance(
                    document,
                    new FileOutputStream("Student_Feedback_Project_Report.pdf")
            );

            document.open();

            // COVER PAGE

            Paragraph title = new Paragraph(
                    "ANONYMOUS STUDENT FEEDBACK SYSTEM",
                    TITLE_FONT
            );

            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph("\n\n\n"));

            Paragraph reportTitle = new Paragraph(
                    "EC2493 - OBJECT ORIENTED PROGRAMMING\n\n"
                    + "SEMESTER PROJECT REPORT",
                    HEADING_FONT
            );

            reportTitle.setAlignment(Element.ALIGN_CENTER);
            document.add(reportTitle);

            document.add(new Paragraph("\n\n"));

            Paragraph details = new Paragraph(
                    "Company: Company D\n\n"
                    + "Project: Development of an Anonymous Student Feedback System\n\n"
                    + "Faculty: Faculty of Engineering, SLIIT\n\n"
                    + "Semester: 2026\n\n"
                    + "Submission Date: 18 December 2026\n\n"
                    + "Group Members: [Insert all member names and IDs]",
                    NORMAL_FONT
            );

            details.setAlignment(Element.ALIGN_CENTER);
            document.add(details);

            document.newPage();

            // 1. EXECUTIVE SUMMARY

            addHeading(document, "1. Executive Summary");

            addText(document,
                    "The Anonymous Student Feedback System is developed to "
                    + "digitize the student feedback collection and reporting "
                    + "process within the Faculty of Engineering. The system "
                    + "aims to provide an efficient method for collecting "
                    + "anonymous student responses, analysing feedback and "
                    + "preparing reports for academic staff.\n\n"
                    + "The project applies object-oriented programming "
                    + "principles using Java. It focuses on improving the "
                    + "efficiency, reliability and confidentiality of the "
                    + "feedback process.");

            // 2. INTRODUCTION

            addHeading(document, "2. Introduction");

            addText(document,
                    "Student feedback is an important part of evaluating "
                    + "the quality of academic modules and teaching methods. "
                    + "Traditional feedback collection and manual analysis "
                    + "can require considerable time and effort.\n\n"
                    + "This project introduces an Anonymous Student Feedback "
                    + "System designed to simplify feedback collection, "
                    + "response management and report preparation.");

            // 3. OBJECTIVES

            addHeading(document, "3. Project Objectives");

            addBullet(document, "To develop a digital student feedback system.");
            addBullet(document, "To maintain student anonymity.");
            addBullet(document, "To collect and store feedback responses.");
            addBullet(document, "To analyse collected feedback.");
            addBullet(document, "To generate structured feedback reports.");
            addBullet(document, "To apply object-oriented programming concepts.");

            // 4. SYSTEM OVERVIEW

            addHeading(document, "4. System Overview");

            addText(document,
                    "The proposed system provides facilities for students "
                    + "to submit feedback and allows authorized staff to "
                    + "manage feedback sessions and review reports.\n\n"
                    + "The main system components include feedback collection, "
                    + "question management, response storage, report "
                    + "generation and administrative functions.");

            // 5. REQUIREMENTS

            addHeading(document, "5. System Requirements");

            addHeading(document, "5.1 Functional Requirements");

            addBullet(document, "Student feedback submission.");
            addBullet(document, "Question management.");
            addBullet(document, "Feedback session management.");
            addBullet(document, "Anonymous response storage.");
            addBullet(document, "Feedback analysis and report generation.");
            addBullet(document, "Report approval and email delivery.");

            addHeading(document, "5.2 Non-Functional Requirements");

            addBullet(document, "Security and confidentiality.");
            addBullet(document, "System reliability.");
            addBullet(document, "User-friendly interface.");
            addBullet(document, "Maintainability.");
            addBullet(document, "Data integrity.");

            // 6. SYSTEM DESIGN

            addHeading(document, "6. System Design");

            addText(document,
                    "The system follows a structured object-oriented design "
                    + "with separate classes responsible for different "
                    + "functionalities. The application uses a layered "
                    + "organization to separate data models, repositories, "
                    + "business logic and user interface components.\n\n"
                    + "The final report should include the implemented "
                    + "architecture diagram, UML use case diagram, class "
                    + "diagram, sequence diagrams, report workflow state "
                    + "diagram and database schema.");

            // 7. OOP CONCEPTS

            addHeading(document, "7. Object-Oriented Programming Concepts");

            addHeading(document, "7.1 Encapsulation");

            addText(document,
                    "Encapsulation is applied by controlling access to "
                    + "class attributes through private fields and "
                    + "appropriate public methods.");

            addHeading(document, "7.2 Inheritance");

            addText(document,
                    "Inheritance allows related classes to share common "
                    + "properties and behaviours through parent and "
                    + "child class relationships.");

            addHeading(document, "7.3 Polymorphism");

            addText(document,
                    "Polymorphism allows objects of different classes "
                    + "to be handled through common parent types or "
                    + "interfaces.");

            addHeading(document, "7.4 Abstraction");

            addText(document,
                    "Abstraction separates essential functionality "
                    + "from implementation details using abstract "
                    + "classes and interfaces.");

            addHeading(document, "7.5 Interfaces and Collections");

            addText(document,
                    "Interfaces define common operations for related "
                    + "classes, while collections provide structured "
                    + "ways to manage groups of objects.");

            // 8. DESIGN PATTERNS

            addHeading(document, "8. Design Patterns");

            addText(document,
                    "The project design should identify and justify "
                    + "at least three suitable design patterns.\n\n"
                    + "Pattern 1: [Insert implemented pattern and its use]\n\n"
                    + "Pattern 2: [Insert implemented pattern and its use]\n\n"
                    + "Pattern 3: [Insert implemented pattern and its use]\n\n"
                    + "The selected patterns should reflect the actual "
                    + "implementation of the project.");

            // 9. DATABASE DESIGN

            addHeading(document, "9. Database Design");

            addText(document,
                    "The system uses structured data storage to maintain "
                    + "questions, feedback sessions, responses and other "
                    + "required information.\n\n"
                    + "The database design should demonstrate appropriate "
                    + "relationships between entities while ensuring "
                    + "that student identities cannot be linked to "
                    + "individual feedback responses.");

            // 10. TESTING

            addHeading(document, "10. Testing and Evaluation");

            addText(document,
                    "Testing is performed to evaluate the correctness "
                    + "and reliability of the developed system.\n\n"
                    + "The test documentation should include the test "
                    + "plan, test cases, expected results, actual results "
                    + "and code coverage information.\n\n"
                    + "Actual testing results: [Insert verified results].");

            // 11. TEAM ROLES

            addHeading(document, "11. Team Roles and Responsibilities");

            addText(document,
                    "The project was developed through teamwork, with "
                    + "responsibilities distributed among group members "
                    + "according to their assigned tasks.");

            PdfPTable roleTable = new PdfPTable(3);
            roleTable.setWidthPercentage(100);

            addTableHeader(roleTable, "Member");
            addTableHeader(roleTable, "Student ID");
            addTableHeader(roleTable, "Role");

            addTableRow(roleTable, "[Member 1]", "[ID]", "[Role]");
            addTableRow(roleTable, "[Member 2]", "[ID]", "[Role]");
            addTableRow(roleTable, "[Member 3]", "[ID]", "[Role]");
            addTableRow(roleTable, "[Member 4]", "[ID]", "[Role]");

            document.add(roleTable);

            // 12. INDIVIDUAL CONTRIBUTIONS

            addHeading(document, "12. Individual Contributions");

            addText(document,
                    "The following table summarizes the contributions "
                    + "made by individual members during the project. "
                    + "The information should be agreed upon by all "
                    + "group members.");

            PdfPTable contributionTable = new PdfPTable(3);
            contributionTable.setWidthPercentage(100);

            addTableHeader(contributionTable, "Member");
            addTableHeader(contributionTable, "Student ID");
            addTableHeader(contributionTable, "Individual Contribution");

            addTableRow(contributionTable,
                    "[Member 1]", "[ID]", "[Actual contribution]");

            addTableRow(contributionTable,
                    "[Member 2]", "[ID]", "[Actual contribution]");

            addTableRow(contributionTable,
                    "[Member 3]", "[ID]", "[Actual contribution]");

            addTableRow(contributionTable,
                    "[Member 4]", "[ID]", "[Actual contribution]");

            document.add(contributionTable);

            // 13. DEVELOPMENT PROCESS

            addHeading(document, "13. Development Process");

            addText(document,
                    "The development process involved requirements "
                    + "analysis, system design, implementation, testing "
                    + "and documentation.\n\n"
                    + "Sprint 1: [Describe completed activities]\n\n"
                    + "Sprint 2: [Describe completed activities]\n\n"
                    + "Sprint 3: [Describe completed activities]\n\n"
                    + "Sprint 4: [Describe completed activities]\n\n"
                    + "Sprint 5: [Describe completed activities].");

            // 14. CHALLENGES

            addHeading(document, "14. Challenges Encountered");

            addText(document,
                    "During development, the team encountered technical "
                    + "and organizational challenges. These included "
                    + "understanding object-oriented relationships, "
                    + "integrating different system components, managing "
                    + "data and ensuring that the system meets the "
                    + "assignment requirements.\n\n"
                    + "Actual challenges and solutions: [Insert details].");

            // 15. LESSONS LEARNED

            addHeading(document, "15. Lessons Learned");

            addText(document,
                    "The project provided practical experience in "
                    + "object-oriented software development, teamwork, "
                    + "system design, programming and software testing. "
                    + "It also improved understanding of how software "
                    + "engineering principles can be applied to solve "
                    + "real-world problems.");

            // 16. CONCLUSION

            addHeading(document, "16. Conclusion");

            addText(document,
                    "The Anonymous Student Feedback System project "
                    + "provides an opportunity to apply object-oriented "
                    + "programming principles to a practical software "
                    + "development problem.\n\n"
                    + "The final outcome and achieved functionality "
                    + "should be evaluated against the requirements "
                    + "specified in the project assignment.");

            // 17. REFERENCES AND DECLARATION

            addHeading(document, "17. References");

            addText(document,
                    "1. EC2493 Object Oriented Programming - Semester "
                    + "Project Specification, 2026.\n\n"
                    + "2. OpenPDF documentation.\n\n"
                    + "3. Java documentation.\n\n"
                    + "4. [Add other resources actually used].");

            addHeading(document, "18. AI Assistance Declaration");

            addText(document,
                    "AI assistance was used as a learning and development "
                    + "aid during the project. The specific tools used "
                    + "and their purposes should be declared accurately "
                    + "in accordance with the academic integrity "
                    + "requirements.");

            document.close();

            System.out.println(
                    "PDF generated successfully!"
            );

            System.out.println(
                    "File: Student_Feedback_Project_Report.pdf"
            );

        } catch (Exception e) {

            System.out.println("Error generating PDF:");
            e.printStackTrace();

        }
    }

    private static void addHeading(
            Document document, String text) throws Exception {

        Paragraph heading = new Paragraph(text, HEADING_FONT);

        heading.setSpacingBefore(12);
        heading.setSpacingAfter(8);

        document.add(heading);
    }

    private static void addText(
            Document document, String text) throws Exception {

        Paragraph paragraph = new Paragraph(text, NORMAL_FONT);

        paragraph.setSpacingAfter(8);

        document.add(paragraph);
    }

    private static void addBullet(
            Document document, String text) throws Exception {

        List list = new List(List.UNORDERED);

        list.add(new ListItem(text, NORMAL_FONT));

        document.add(list);
    }

    private static void addTableHeader(
            PdfPTable table, String text) {

        PdfPCell cell = new PdfPCell(
                new Phrase(text, HEADING_FONT)
        );

        cell.setPadding(6);

        table.addCell(cell);
    }

    private static void addTableRow(
            PdfPTable table,
            String member,
            String id,
            String contribution) {

        table.addCell(new Phrase(member, NORMAL_FONT));
        table.addCell(new Phrase(id, NORMAL_FONT));
        table.addCell(new Phrase(contribution, NORMAL_FONT));
    }
}
