import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class QuizManager {

    public QuizManager() {
    }

    public void startQuiz(Scanner scanner, int numberOfQuestions) {
        System.out.println("\n--- Profiles & Categories ---");
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine().trim();
        if (userName.isEmpty()) {
            userName = "Anonymous";
        }

        System.out.println("\nSelect a category:");
        System.out.println("1. All Categories");
        System.out.println("2. Core Java");
        System.out.println("3. OOP Concepts");
        System.out.println("4. Basic Syntax");
        System.out.print("Choice: ");
        String catChoice = scanner.nextLine().trim();
        String selectedCategory = null;
        if (catChoice.equals("2")) selectedCategory = "Core Java";
        else if (catChoice.equals("3")) selectedCategory = "OOP Concepts";
        else if (catChoice.equals("4")) selectedCategory = "Basic Syntax";

        System.out.println("\n========================");
        System.out.println("   QUIZ STARTING NOW");
        System.out.println("========================");

        ArrayList<Question> allQuestions = QuestionBank.getPreloadedQuestions();

        if (selectedCategory != null) {
            ArrayList<Question> filtered = new ArrayList<>();
            for (Question q : allQuestions) {
                if (q.getCategory().equals(selectedCategory)) {
                    filtered.add(q);
                }
            }
            allQuestions = filtered;
        }

        Collections.shuffle(allQuestions);

        int totalQuestions = Math.min(numberOfQuestions, allQuestions.size());
        if (totalQuestions == 0) {
            System.out.println("No questions found for the selected category!");
            return;
        }
        int score = 0;

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < totalQuestions; i++) {
            Question currentQuestion = allQuestions.get(i);
            
            System.out.println();
            currentQuestion.displayQuestion(i + 1);

            char userAnswer = getUserInput(scanner);

            if (currentQuestion.checkAnswer(userAnswer)) {
                System.out.println("Correct! \u2713");
                score++;
            } else {
                System.out.println("Incorrect. \u2717 The correct answer was: " + currentQuestion.getCorrectAnswer());
            }
        }

        long endTime = System.currentTimeMillis();
        long timeTakenSeconds = (endTime - startTime) / 1000;

        System.out.println("\n========================");
        System.out.println("      QUIZ FINISHED");
        System.out.println("========================");
        double percentage = ((double) score / totalQuestions) * 100;
        System.out.printf("User: %s\n", userName);
        System.out.printf("Time Taken: %d seconds\n", timeTakenSeconds);
        System.out.printf("Total Score: %d / %d\n", score, totalQuestions);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("========================\n");
    }

    private char getUserInput(Scanner scanner) {
        char answer = ' ';
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Your answer (A/B/C/D): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() == 1) {
                answer = input.charAt(0);
                if (answer == 'A' || answer == 'B' || answer == 'C' || answer == 'D') {
                    validInput = true;
                } else {
                    System.out.println("Invalid option. Please enter A, B, C, or D.");
                }
            } else {
                System.out.println("Invalid format. Please submit exactly one letter.");
            }
        }
        return answer;
    }
}