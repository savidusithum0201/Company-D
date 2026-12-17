package com.mycompany.viva;

import java.util.ArrayList;

public class MultipleChoiceQuestion extends Question {

    private final ArrayList<String> options;

    public MultipleChoiceQuestion(int questionId,
                                  String questionText,
                                  boolean required) {

        super(questionId, questionText, required);
        options = new ArrayList<>();
    }

    public void addOption(String option) {

        if (option != null && !option.isBlank()
                && !options.contains(option)) {

            options.add(option);
        }
    }

    public void removeOption(String option) {
        options.remove(option);
    }

    public ArrayList<String> getOptions() {
        return new ArrayList<>(options);
    }

    @Override
    public boolean validateAnswer(String answer) {

        if (answer == null || answer.isBlank()) {
            return !isRequired();
        }

        return options.contains(answer);
    }
}
