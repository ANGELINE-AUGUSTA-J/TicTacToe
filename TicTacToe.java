import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TicTacToe {

    private static char[][] board;
    private static String player1Name, player2Name;
    private static char player1Symbol, player2Symbol;
    private static String currentPlayerName;
    private static char currentPlayerSymbol;
    private static int moveCount;

    private static final Map<String, Integer> scoreboard = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Setup players
        System.out.println("Welcome to Enhanced Tic-Tac-Toe (with Scoreboard)!");
        System.out.print("Enter name for Player 1: ");
        player1Name = scanner.nextLine();

        System.out.print("Choose your symbol (X or O): ");
        player1Symbol = scanner.next().toUpperCase().charAt(0);
        while (player1Symbol != 'X' && player1Symbol != 'O') {
            System.out.print("Invalid symbol. Choose X or O: ");
            player1Symbol = scanner.next().toUpperCase().charAt(0);
        }

        player2Symbol = (player1Symbol == 'X') ? 'O' : 'X';
        scanner.nextLine(); // Consume newline

        System.out.print("Enter name for Player 2: ");
        player2Name = scanner.nextLine();

        // Initialize scoreboard
        scoreboard.put(player1Name, 0);
        scoreboard.put(player2Name, 0);

        boolean playAgain;

        do {
            initBoard();
            currentPlayerName = player1Name;
            currentPlayerSymbol = player1Symbol;
            boolean gameEnded = false;

            printBoardWithPositions();

            while (!gameEnded) {
                System.out.println(currentPlayerName + " (" + currentPlayerSymbol + "), enter your move (1-9): ");
                int position = scanner.nextInt();

                if (position >= 1 && position <= 9) {
                    int row = (position - 1) / 3;
                    int col = (position - 1) % 3;

                    if (board[row][col] == ' ') {
                        board[row][col] = currentPlayerSymbol;
                        moveCount++;
                        printBoard();

                        if (checkWin()) {
                            System.out.println(currentPlayerName + " wins the game in " + moveCount + " moves!");
                            scoreboard.put(currentPlayerName, scoreboard.get(currentPlayerName) + 1);
                            gameEnded = true;
                        } else if (isBoardFull()) {
                            System.out.println("It's a draw!");
                            gameEnded = true;
                        } else {
                            switchPlayer();
                        }
                    } else {
                        System.out.println("That position is already taken. Try again.");
                    }
                } else {
                    System.out.println("Invalid input. Enter a number between 1 and 9.");
                }
            }

            printScoreboard();

            System.out.print("Do you want to play again? (yes/no): ");
            scanner.nextLine(); // Consume newline
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");

        } while (playAgain);

        System.out.println("Thanks for playing!");
        scanner.close();
    }

    private static void initBoard() {
        board = new char[][]{
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        moveCount = 0;
    }

    private static void printBoardWithPositions() {
        System.out.println("Use this guide for positions:");
        System.out.println(" 1 | 2 | 3 ");
        System.out.println("---+---+---");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println("---+---+---");
        System.out.println(" 7 | 8 | 9 ");
        System.out.println();
        printBoard();
    }

    private static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    private static void switchPlayer() {
        if (currentPlayerSymbol == player1Symbol) {
            currentPlayerSymbol = player2Symbol;
            currentPlayerName = player2Name;
        } else {
            currentPlayerSymbol = player1Symbol;
            currentPlayerName = player1Name;
        }
    }

    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }

    private static boolean checkWin() {
        // Rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == currentPlayerSymbol &&
                 board[i][1] == currentPlayerSymbol &&
                 board[i][2] == currentPlayerSymbol) ||
                (board[0][i] == currentPlayerSymbol &&
                 board[1][i] == currentPlayerSymbol &&
                 board[2][i] == currentPlayerSymbol)) {
                return true;
            }
        }

        // Diagonals
        return (board[0][0] == currentPlayerSymbol &&
                board[1][1] == currentPlayerSymbol &&
                board[2][2] == currentPlayerSymbol) ||
               (board[0][2] == currentPlayerSymbol &&
                board[1][1] == currentPlayerSymbol &&
                board[2][0] == currentPlayerSymbol);
    }

    private static void printScoreboard() {
        System.out.println("\n Scoreboard:");
        System.out.println("------------------");
        for (Map.Entry<String, Integer> entry : scoreboard.entrySet()) {
            System.out.printf("%s : %d win(s)%n", entry.getKey(), entry.getValue());
        }
        System.out.println("------------------\n");
    }
}
