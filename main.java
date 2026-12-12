import java.util.Scanner;


public class Main {

    // PARALLEL ARRAYS (Question Bank)
    private static final String[] questions = {
        "What does \"www\" stand for?",
        "Who painted the Mona Lisa?",
        "In what year was the internet opened to the public?",
        "What is the capital of Japan?",
        "What is the chemical symbol for Gold?",
        "Who wrote \"Romeo and Juliet\"?",
        "What is the largest planet in our solar system?"
    };

    private static final String[] optA = {
        "World Wide Web", "Kawhi Leonard", "1992", "Seoul", "Go", "Charles Dickens", "Mars"
    };

    private static final String[] optB = {
        "World Wrestling Web", "Leonardo DiCaprio", "1993", "Beijing", "Gd", "William Shakespeare", "Saturn"
    };

    private static final String[] optC = {
        "World War Web", "Leonardo da Vinci", "1994", "Tokyo", "Au", "Jane Austen", "Jupiter"
    };

    // Correct answer stored as a char: 'a', 'b', or 'c'
    private static final char[] correct = {'a', 'c', 'b', 'c', 'c', 'b', 'c'};

    private static final String[] explanations = {
        "\"www\" is short for World Wide Web, the system of interconnected webpages and websites on the internet.",
        "Leonardo da Vinci, an Italian Renaissance artist, painted the Mona Lisa between 1503 and 1506.",
        "In 1993, the first popular web browser (Mosaic) was released, and the World Wide Web became publicly available.",
        "Tokyo has been the capital of Japan since 1868 and is one of the most populous cities in the world.",
        "The symbol Au comes from the Latin word \"aurum,\" meaning gold.",
        "William Shakespeare wrote Romeo and Juliet around 1595, and it remains one of his most famous plays.",
        "Jupiter is the largest planet, with a mass more than twice that of all other planets combined."
    };

    // Starting lives
    private static final int STARTING_LIVES = 3;

    // MAIN
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("-----== Welcome to Quiz Game with Lives! ==-----");
        System.out.print("Enter \"yes\" to continue or any key to exit : ");
        String start = scanner.nextLine().trim();

        if (!start.equalsIgnoreCase("yes")) {
            System.out.println("Goodbye!");
            scanner.close();
            return;
        }

        int lives = STARTING_LIVES;
        System.out.println("You have " + lives + " lives.\n");

        // Show the question bank
        System.out.println("Available Questions (Choose 3):");
        for (int i = 0; i < questions.length; i++) {
            System.out.println("[" + (i + 1) + "] " + questions[i]);
        }
        System.out.println();

        // Read exactly 3 separate question numbers
        int[] chosen = readThreeChoices(scanner, questions.length);

        System.out.println("\nYou selected:");
        for (int idx : chosen) {
            System.out.println("- Question " + (idx + 1) + ": " + questions[idx]);
        }
        System.out.println();

        // Track correctness for the final summary
        boolean[] answeredCorrectly = new boolean[chosen.length];

        // GAME LOOP
        for (int q = 0; q < chosen.length; q++) {
            int index = chosen[q];
            boolean solved = false;

            System.out.println("---------------------------------------------");
            System.out.println("Question " + (q + 1) + " of " + chosen.length
                    + " (Your choice #" + (index + 1) + ")");
            System.out.println(questions[index]);
            System.out.println("[a] " + optA[index]);
            System.out.println("[b] " + optB[index]);
            System.out.println("[c] " + optC[index]);

            // Repeat the SAME question until correct or out of lives
            while (!solved && lives > 0) {
                System.out.print("\nYour answer: ");
                String input = scanner.nextLine().trim().toLowerCase();

                if (input.isEmpty()) {
                    continue;
                }
                char answer = input.charAt(0);

                if (answer == correct[index]) {
                    System.out.println("\u2705 Correct!");
                    System.out.println("\uD83D\uDCA1 Explanation: " + explanations[index]);
                    answeredCorrectly[q] = true;
                    solved = true;
                    System.out.println("\nMoving to next question...\n");
                } else {
                    lives--;
                    System.out.println("\u274C Wrong answer! Lives remaining: " + lives);
                    if (lives > 0) {
                        System.out.println("Try again (same question):");
                    }
                }
            }

            // Loss condition, reveal the correct answer and stop
            if (lives == 0) {
                System.out.println("\n--- You Lost! ---");
                System.out.println("You ran out of lives on Question " + (q + 1) + ".");
                System.out.println("The correct answer was: [" + correct[index] + "] "
                        + getCorrectOption(index));
                System.out.println("\uD83D\uDCA1 Explanation: " + explanations[index]);
                System.out.println("Game over. Better luck next time!");
                scanner.close();
                return;
            }
        }

        // WIN SUMMARY
        System.out.println("---------------------------------------------");
        System.out.println("-- Congratulations! You Won! --");
        System.out.println("-- Your Results --");
        for (int q = 0; q < chosen.length; q++) {
            int index = chosen[q];
            System.out.println("#" + (q + 1) + " Correct! [" + correct[index] + "] "
                    + getCorrectOption(index));
            System.out.println("   -> Explanation: " + explanations[index]);
        }
        System.out.println("\nTotal Score: " + chosen.length + "/" + chosen.length + " - Perfect!");

        scanner.close();
    }

    // HELPER METHODS

    /**
     * Keeps prompting until the input is normally valid. Reads exactly 3 valid, separate question numbers from the user.
     */
    private static int[] readThreeChoices(Scanner scanner, int totalQuestions) {
        int[] chosen = new int[3];

        while (true) {
            System.out.print("Enter the numbers of 3 questions you want\n(separated by space): ");
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");

            if (parts.length != 3) {
                System.out.println("Please enter exactly 3 numbers separated by spaces.");
                continue;
            }

            boolean valid = true;
            boolean[] seen = new boolean[totalQuestions];

            for (int i = 0; i < 3; i++) {
                int num;
                try {
                    num = Integer.parseInt(parts[i]);
                } catch (NumberFormatException e) {
                    valid = false;
                    break;
                }
                if (num < 1 || num > totalQuestions || seen[num - 1]) {
                    valid = false;
                    break;
                }
                seen[num - 1] = true;
                chosen[i] = num - 1; // convert to 0-based index
            }

            if (valid) {
                return chosen;
            }
            System.out.println("Invalid input. Use 3 distinct numbers between 1 and "
                    + totalQuestions + ".");
        }
    }

    /**
     * Returns the text of the correct option for a given question index.
     */
    private static String getCorrectOption(int index) {
        switch (correct[index]) {
            case 'a': return optA[index];
            case 'b': return optB[index];
            case 'c': return optC[index];
            default:  return "Unknown";
        }
    }
}