import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    // ANSI Colors
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String MAGENTA = "\u001B[95m";

    public static final int BOX_WIDTH = 60;

    // Box Drawing Helpers
    public static void printBox(String title, String color) {
        System.out.println(color + "╔" + "═".repeat(BOX_WIDTH) + "╗" + RESET);
        System.out.println(color + "║" + RESET + centerText(title, BOX_WIDTH) + color + "║" + RESET);
        System.out.println(color + "╚" + "═".repeat(BOX_WIDTH) + "╝" + RESET);
    }

    public static void printMenuBox(String[] items, String color) {
        System.out.println(color + "┌" + "─".repeat(BOX_WIDTH) + "┐" + RESET);
        for (String item : items) {
            int padding = BOX_WIDTH - item.length() - 1;
            if (padding < 0) padding = 0;
            System.out.println(color + "│" + RESET + " " + item + " ".repeat(padding) + color + "│" + RESET);
        }
        System.out.println(color + "└" + "─".repeat(BOX_WIDTH) + "┘" + RESET);
    }

    public static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }

    // Simplified Loading Screen (with circular spinner)
    public static void loadingScreen() {
        System.out.flush();
        System.out.println("\n");
        printBox("ROCK PAPER SCISSORS", CYAN);
        System.out.println("\n" + YELLOW + "━━━━━━ GET READY TO PLAY! ━━━━━━" + RESET);

        String[] spinner = {"|", "/", "—", "\\"};

        System.out.print("\n" + GREEN + "  Loading " + RESET);

        // Animate spinner
        for (int i = 0; i < 20; i++) { // Adjust for longer/shorter loading
            System.out.print("\r" + GREEN + "  Loading " + spinner[i % spinner.length] + RESET);
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.print("\r" + GREEN + "  Loading ✓" + RESET + "\n");

        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n" + GREEN + "✓ Game Loaded Successfully!" + RESET);
        System.out.println(CYAN + "Let's play Rock Paper Scissors!\n" + RESET);
    }

    // Get choice name
    public static String getChoiceName(int choice) {
        if (choice == 1) return "Rock";
        else if (choice == 2) return "Paper";
        else if (choice == 3) return "Scissors";
        return "Invalid";
    }

    // Get choice emoji
    public static String getChoiceEmoji(int choice) {
        if (choice == 1) return "✊";
        else if (choice == 2) return "✋";
        else if (choice == 3) return "✌️";
        return "❓";
    }

    // Determine winner
    public static int determineWinner(int playerChoice, int computerChoice) {
        if (playerChoice == computerChoice) {
            return 0; // Tie
        } else if ((playerChoice == 1 && computerChoice == 3) ||
                   (playerChoice == 2 && computerChoice == 1) ||
                   (playerChoice == 3 && computerChoice == 2)) {
            return 1; // Player wins
        } else {
            return 2; // Computer wins
        }
    }

    // Play Game
    public static void playGame(Scanner sc) {
        System.out.flush();
        System.out.println("\n");
        printBox("ROCK PAPER SCISSORS GAME", MAGENTA);
        System.out.println();

        System.out.print(MAGENTA + "►" + RESET + " How many rounds do you want to play? (1-5): ");
        int totalRounds = sc.nextInt();

        if (totalRounds < 1 || totalRounds > 5) {
            System.out.println("\n" + RED + "✗ Invalid number of rounds! Please choose between 1-5." + RESET);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return;
        }

        int playerScore = 0;
        int computerScore = 0;
        Random random = new Random();

        System.out.println("\n" + YELLOW + "═".repeat(BOX_WIDTH + 2) + RESET);
        System.out.println(CYAN + "  Let's play " + totalRounds + " round(s)!" + RESET);
        System.out.println(YELLOW + "═".repeat(BOX_WIDTH + 2) + RESET);

        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        for (int round = 1; round <= totalRounds; round++) {
            System.out.println("\n" + PURPLE + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
            System.out.println(YELLOW + "  ROUND " + round + " of " + totalRounds + RESET);
            System.out.println(PURPLE + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);

            String[] choices = {
                "1. Rock ✊",
                "2. Paper ✋",
                "3. Scissors ✌️"
            };
            printMenuBox(choices, BLUE);

            System.out.print("\n" + BLUE + "►" + RESET + " Enter your choice (1-3): ");
            int playerChoice = sc.nextInt();

            if (playerChoice < 1 || playerChoice > 3) {
                System.out.println(RED + "  ✗ Invalid choice! Skipping this round." + RESET);
                continue;
            }

            int computerChoice = random.nextInt(3) + 1;

            System.out.println("\n" + CYAN + "  You chose: " + getChoiceEmoji(playerChoice) + " " + getChoiceName(playerChoice) + RESET);
            System.out.println(YELLOW + "  Computer chose: " + getChoiceEmoji(computerChoice) + " " + getChoiceName(computerChoice) + RESET);

            int result = determineWinner(playerChoice, computerChoice);

            System.out.println();
            if (result == 0) {
                System.out.println(BLUE + "  ═══ It's a TIE! ═══" + RESET);
            } else if (result == 1) {
                System.out.println(GREEN + "  ✓✓✓ YOU WIN THIS ROUND! ✓✓✓" + RESET);
                playerScore++;
            } else {
                System.out.println(RED + "  ✗✗✗ COMPUTER WINS THIS ROUND! ✗✗✗" + RESET);
                computerScore++;
            }

            System.out.println("\n" + PURPLE + "  Current Score:" + RESET);
            System.out.println(GREEN + "    Player: " + playerScore + RESET + " | " + RED + "Computer: " + computerScore + RESET);

            if (round < totalRounds) {
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        // Final Results
        System.out.println("\n" + YELLOW + "═".repeat(BOX_WIDTH + 2) + RESET);
        System.out.println(MAGENTA + "  FINAL RESULTS" + RESET);
        System.out.println(YELLOW + "═".repeat(BOX_WIDTH + 2) + RESET);
        System.out.println(GREEN + "  Your Score: " + playerScore + RESET);
        System.out.println(RED + "  Computer Score: " + computerScore + RESET);
        System.out.println(YELLOW + "═".repeat(BOX_WIDTH + 2) + RESET);

        if (playerScore > computerScore) {
            System.out.println(GREEN + "\n  🎉🎉🎉 CONGRATULATIONS! YOU WON THE GAME! 🎉🎉🎉" + RESET);
        } else if (playerScore < computerScore) {
            System.out.println(RED + "\n  💔 GAME OVER! THE COMPUTER WON! 💔" + RESET);
        } else {
            System.out.println(BLUE + "\n  🤝 IT'S A DRAW! WELL PLAYED! 🤝" + RESET);
        }
        System.out.println();
    }

    // How to Play
    public static void howToPlay() {
        System.out.flush();
        System.out.println("\n");
        printBox("HOW TO PLAY", PURPLE);
        System.out.println();

        String[] rules = {
            "GAME RULES:",
            "",
            "• Rock ✊ beats Scissors ✌️",
            "• Scissors ✌️ beats Paper ✋",
            "• Paper ✋ beats Rock ✊",
            "",
            "GAME FLOW:",
            "",
            "1. Choose the number of rounds (1-5)",
            "2. Select your choice: Rock, Paper, or Scissors",
            "3. The computer will randomly choose",
            "4. The winner follows the rules above",
            "5. Player with most wins wins the game!"
        };

        printMenuBox(rules, PURPLE);
        System.out.println();
    }

    // Main Menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadingScreen();

        while (true) {
            System.out.flush();
            System.out.println("\n");
            printBox("MAIN MENU", CYAN);
            System.out.println();

            String[] menuItems = {
                "1. Play Game",
                "2. How to Play",
                "3. Exit"
            };
            printMenuBox(menuItems, CYAN);

            System.out.print("\n" + CYAN + "►" + RESET + " Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                playGame(sc);
            } else if (choice == 2) {
                howToPlay();
            } else if (choice == 3) {
                System.out.flush();
                System.out.println("\n");
                printBox("GOODBYE!", RED);
                System.out.println("\n" + RED + "Thanks for playing! See you next time! 👋" + RESET + "\n");
                break;
            } else {
                System.out.println("\n" + RED + "✗ Invalid choice! Try again." + RESET);
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.print("\n" + CYAN + "Press Enter to return to main menu..." + RESET);
            try {
                System.in.read();
                sc.nextLine();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sc.close();
    }
}