package com.companyd.feedback.service;

import com.companyd.feedback.model.Answer;
import com.companyd.feedback.repository.AnswerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackAnalysisService {

    private final AnswerRepository answerRepository;

    // Constructor
    public FeedbackAnalysisService(AnswerRepository answerRepository) {
        this.answerRepository = answerRepository;
    }

    // Calculate the average rating
    public double calculateAverageRating() {

        List<Answer> answers = answerRepository.findAll();

        if (answers.isEmpty()) {
            return 0.0;
        }

        double total = 0;
        int count = 0;

        for (Answer answer : answers) {

            try {
                double rating = Double.parseDouble(answer.getAnswerValue());
                total += rating;
                count++;

            } catch (NumberFormatException e) {
                // Ignore answers that are not numerical ratings
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return total / count;
    }

    // Get total number of answers
    public int getTotalAnswers() {
        return answerRepository.findAll().size();
    }
}
