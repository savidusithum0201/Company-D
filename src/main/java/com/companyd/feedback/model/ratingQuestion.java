package com.mycompany.viva;

public class RatingQuestion extends Question {

    private final int minRating = 1;
    private final int maxRating = 5;

    public RatingQuestion(int questionId, String questionText,
                          boolean required) {
        super(questionId, questionText, required);
    }

    public int getMinRating() {
        return minRating;
    }

    public int getMaxRating() {
        return maxRating;
    }

    @Override
    public boolean validateAnswer(String answer) {

        if (answer == null || answer.isBlank()) {
            return !isRequired();
        }

        try {
            int rating = Integer.parseInt(answer);

            return rating >= minRating && rating <= maxRating;

        } catch (NumberFormatException e) {
            return false;
        }
    }
}
