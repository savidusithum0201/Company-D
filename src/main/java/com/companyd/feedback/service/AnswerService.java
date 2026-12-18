package com.companyd.feedback.service;

import com.companyd.feedback.model.Answer;
import com.companyd.feedback.repository.AnswerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnswerService {

    private final AnswerRepository answerRepository;

    // Constructor
    public AnswerService(AnswerRepository answerRepository) {
        this.answerRepository = answerRepository;
    }

    // Get all answers
    public List<Answer> getAllAnswers() {
        return answerRepository.findAll();
    }

    // Get answer by ID
    public Optional<Answer> getAnswerById(Long id) {
        return answerRepository.findById(id);
    }

    // Save an answer
    public Answer saveAnswer(Answer answer) {
        return answerRepository.save(answer);
    }

    // Delete an answer
    public void deleteAnswer(Long id) {
        answerRepository.deleteById(id);
    }
}
