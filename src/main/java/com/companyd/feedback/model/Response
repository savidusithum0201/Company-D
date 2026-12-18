package com.companyd.feedback.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Response {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long responseId;

    private LocalDate responseDate;

    @OneToMany(mappedBy = "response",
               cascade = CascadeType.ALL,
               orphanRemoval = true)
    private List<Answer> answers = new ArrayList<>();

    public Response() {
        this.responseDate = LocalDate.now();
    }

    public Long getResponseId() {
        return responseId;
    }

    public LocalDate getResponseDate() {
        return responseDate;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void addAnswer(Answer answer) {
        answers.add(answer);
        answer.setResponse(this);
    }
}
