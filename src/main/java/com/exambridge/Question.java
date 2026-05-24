package com.exambridge;

import java.io.Serializable;
import java.util.List;

/**
 * Abstraction
 * Implements Serializable to allow standard deep Object Stream network passage.
 */
public abstract class Question implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String type; 
    private String prompt;
    private int points;

    public Question(String type, String prompt, int points) {
        this.type = type;
        this.prompt = prompt;
        this.points = points;
    }

    // Encapsulation
    public String getType() { return type; }
    public String getPrompt() { return prompt; }
    public int getPoints() { return points; }

    // Polymorphic contracts to override
    public abstract String getDisplayString();
    public abstract boolean validateAnswer(String studentInput);
}

/**
 * Inheritance: Specialization for Multiple Choice options
 */
class MultipleChoiceQuestion extends Question {
    private static final long serialVersionUID = 1L;
    
    private List<String> options;
    private char correctOption;

    public MultipleChoiceQuestion(String prompt, int points, List<String> options, char correctOption) {
        super("MultipleChoice", prompt, points);
        this.options = options;
        this.correctOption = Character.toUpperCase(correctOption);
    }

    @Override
    public String getDisplayString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[MULTIPLE CHOICE - ").append(getPoints()).append(" pts]\n")
          .append(getPrompt()).append("\n");
        for (int i = 0; i < options.size(); i++) {
            sb.append("  ").append((char)('A' + i)).append(". ").append(options.get(i)).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean validateAnswer(String studentInput) {
        if (studentInput == null || studentInput.trim().isEmpty()) return false;
        char cleanInput = Character.toUpperCase(studentInput.trim().charAt(0));
        return cleanInput == correctOption;
    }
}

/**
 * Inheritance: Specialization for True or False tracking
 */
class TrueFalseQuestion extends Question {
    private static final long serialVersionUID = 1L;
    
    private boolean correctAnswer;

    public TrueFalseQuestion(String prompt, int points, boolean correctAnswer) {
        super("TrueFalse", prompt, points);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public String getDisplayString() {
        return "[TRUE OR FALSE - " + getPoints() + " pts]\n" +
                getPrompt() + "\n  (T) True\n  (F) False\n";
    }

    @Override
    public boolean validateAnswer(String studentInput) {
        if (studentInput == null || studentInput.trim().isEmpty()) return false;
        String cleanInput = studentInput.trim().toLowerCase();
        boolean parsed = cleanInput.startsWith("t") || cleanInput.equals("true");
        return parsed == correctAnswer;
    }
}