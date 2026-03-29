public class Question {
    private String text;
    private String[] options;
    private char correctAnswer;
    private String category;

    /**
     * Constructor for Question object
     * @param text The question text
     * @param options Array of 4 options for the answer
     * @param correctAnswer The correct option character ('A', 'B', 'C', or 'D')
     * @param category The category or topic of the question
     */
    public Question(String text, String[] options, char correctAnswer, String category) {
        this.text = text;
        this.options = options;
        this.correctAnswer = Character.toUpperCase(correctAnswer);
        this.category = category;
    }

    // Getters
    public String getCategory() {
        return category;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    public char getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * Helper method to display the question nicely in the console.
     * @param questionNumber The current question number
     */
    public void displayQuestion(int questionNumber) {
        System.out.println("Q" + questionNumber + ": " + text);
        char optionLetter = 'A';
        for (String option : options) {
            System.out.println(optionLetter + ") " + option);
            optionLetter++;
        }
    }

    /**
     * Validates if the selected answer matches the correct one.
     * @param answer The user's input
     * @return true if correct, false otherwise
     */
    public boolean checkAnswer(char answer) {
        return Character.toUpperCase(answer) == correctAnswer;
    }
}