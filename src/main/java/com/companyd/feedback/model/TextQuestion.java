package com.mycompany.viva;

public class TextQuestion extends Question {

    private final int maxLength = 500;

public TextQuestion(String questionId, String prompt,
                    boolean mandatory) {

    super(questionId, prompt, mandatory);
}

    public int getMaxLength() {
        return maxLength;
    }

    @Override
public boolean validate(Answer answer) {
    
        if (answer == null || answer.isBlank()) {
            return !isRequired();
        }

        return answer.length() <= maxLength;
    }
}
