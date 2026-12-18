package com.mycompany.mavenproject3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Admin question set management (branch: feature/d2-admin-question-management).
 * Stores questions in memory (Map keyed by questionId) and lets the admin
 * add, edit, delete, list, activate/deactivate and attach questions to a FeedbackSession.
 *
 * Depends on teammates' classes: Question and FeedbackSession.
 */
public class QuestionManager {

    private final Map<String, Question> questions = new LinkedHashMap<>();

    /** Add a question (built by the teammate's Question subclasses). */
    public void addQuestion(Question question) {
        if (question == null) {
            throw new IllegalArgumentException("Question cannot be null.");
        }
        requireText(question.getText());
        if (questions.containsKey(question.getQuestionId())) {
            throw new IllegalArgumentException(
                    "A question with id " + question.getQuestionId() + " already exists.");
        }
        questions.put(question.getQuestionId(), question);
    }

    /** Change the text of an existing question. */
    public void editQuestion(String questionId, String newText) {
        requireText(newText);
        findOrThrow(questionId).setText(newText.trim());
    }

    /** Remove a question from the question set. */
    public void deleteQuestion(String questionId) {
        findOrThrow(questionId);
        questions.remove(questionId);
    }

    /** All questions, in the order they were added. */
    public List<Question> listQuestions() {
        return new ArrayList<>(questions.values());
    }

    /** Only active questions. */
    public List<Question> listActiveQuestions() {
        return questions.values().stream()
                .filter(Question::isActive)
                .collect(Collectors.toList());
    }

    public void activateQuestion(String questionId) {
        findOrThrow(questionId).setActive(true);
    }

    public void deactivateQuestion(String questionId) {
        findOrThrow(questionId).setActive(false);
    }

    /** Assign a question to a feedback session. */
    public void attachToSession(String questionId, FeedbackSession session) {
        if (session == null) {
            throw new IllegalArgumentException("Session cannot be null.");
        }
        Question question = findOrThrow(questionId);
        if (!question.isActive()) {
            throw new IllegalStateException("Inactive question " + questionId + " cannot be attached.");
        }
        if (session.getStatus() == SessionStatus.CLOSED) {
            throw new IllegalStateException(
                    "Session " + session.getSessionId() + " is closed; questions cannot be added.");
        }
        if (session.getQuestions().contains(question)) {
            throw new IllegalStateException(
                    "Question " + questionId + " is already attached to session " + session.getSessionId());
        }
        session.addQuestion(question);
    }

    public Question getQuestion(String questionId) {
        return findOrThrow(questionId);
    }

    // ---------- helpers ----------
    private Question findOrThrow(String questionId) {
        Question q = questions.get(questionId);
        if (q == null) {
            throw new IllegalArgumentException("No question found with id: " + questionId);
        }
        return q;
    }

    private void requireText(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty.");
        }
    }
}
