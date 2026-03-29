import java.util.Scanner;
import java.util.InputMismatchException;

public class Quiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuizManager manager = new QuizManager();
        boolean running = true;

        System.out.println("===============================");
        System.out.println("   Quiz/Test Generator System  ");
        System.out.println("       Learning Platform       ");
        System.out.println("===============================");

        while (running) {
            System.out.println("\nMAIN MENU:");
            System.out.println("1. Start Quiz (20 Questions)");
            System.out.println("2. Exit");
            System.out.print("Please select an option (1-2): ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline left-over from nextInt()

                switch (choice) {
                    case 1:
                        manager.startQuiz(scanner, 20);
                        break;
                    case 2:
                        System.out.println("\nExiting system. Thank you for using Quiz/Test Generator!");
                        running = false;
                        break;
                    default:
                        System.out.println("\nInvalid choice. Please enter 1 or 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid input. Please enter a valid number.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
