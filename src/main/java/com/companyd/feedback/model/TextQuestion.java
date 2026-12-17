package model;

public class TextQuestion extends Question {

    private final int maxLength = 500;

    public TextQuestion(int questionId, String questionText,
                        boolean required) {
        super(questionId, questionText, required);
    }

    public int getMaxLength() {
        return maxLength;
    }

    @Override
    public boolean validateAnswer(String answer) {

        if (answer == null || answer.isBlank()) {
            return !isRequired();
        }

        return answer.length() <= maxLength;
    }
}