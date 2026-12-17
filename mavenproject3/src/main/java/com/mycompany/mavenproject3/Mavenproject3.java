package com.mycompany.mavenproject3;

import java.time.LocalDate;

/** Hard-coded test scenario for QuestionManager. */
public class Mavenproject3 {
    public static void main(String[] args) {
        QuestionManager manager = new QuestionManager();

        System.out.println("--- Scenario 1: add and list ---");
        manager.addQuestion(new SimpleQuestion("Q1", "How clear were the lectures?"));
        manager.addQuestion(new SimpleQuestion("Q2", "Was the workload reasonable?"));
        manager.addQuestion(new SimpleQuestion("Q3", "Any other comments?"));
        manager.listQuestions().forEach(System.out::println);

        System.out.println("\n--- Scenario 2: edit ---");
        manager.editQuestion("Q3", "Do you have any additional comments?");
        System.out.println(manager.getQuestion("Q3"));

        System.out.println("\n--- Scenario 3: deactivate / activate ---");
        manager.deactivateQuestion("Q2");
        System.out.println("Active only:");
        manager.listActiveQuestions().forEach(System.out::println);
        manager.activateQuestion("Q2");
        System.out.println("Active after re-activating Q2: " + manager.listActiveQuestions().size());

        System.out.println("\n--- Scenario 4: attach to session ---");
        FeedbackSession session = new FeedbackSession("FS-001", "2026 Sem 1",
                LocalDate.now(), LocalDate.now().plusDays(14), 120);
        manager.attachToSession("Q1", session);
        manager.attachToSession("Q2", session);
        System.out.println("Session questions: " + session.getQuestions().size());

        System.out.println("\n--- Scenario 5: delete ---");
        manager.deleteQuestion("Q3");
        System.out.println("Total questions now: " + manager.listQuestions().size());

        System.out.println("\n--- Scenario 6: error cases ---");
        try { manager.addQuestion(new SimpleQuestion("Q1", "Duplicate id")); }
        catch (IllegalArgumentException e) { System.out.println("Expected: " + e.getMessage()); }
        try { manager.editQuestion("Q1", "   "); }
        catch (IllegalArgumentException e) { System.out.println("Expected: " + e.getMessage()); }
        try { manager.deleteQuestion("Q99"); }
        catch (IllegalArgumentException e) { System.out.println("Expected: " + e.getMessage()); }
        try { manager.attachToSession("Q1", session); }
        catch (IllegalStateException e) { System.out.println("Expected: " + e.getMessage()); }
        manager.deactivateQuestion("Q1");
        try { manager.attachToSession("Q1", new FeedbackSession("FS-002", "2026 Sem 2",
                LocalDate.now(), LocalDate.now().plusDays(7), 50)); }
        catch (IllegalStateException e) { System.out.println("Expected: " + e.getMessage()); }
        session.close();
        manager.activateQuestion("Q1");
        try { manager.attachToSession("Q1", session); }
        catch (IllegalStateException e) { System.out.println("Expected: " + e.getMessage()); }
    }
}
