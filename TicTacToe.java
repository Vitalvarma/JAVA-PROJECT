import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        char player = 'X';
        int moves = 0;
        boolean gameOver = false;

        System.out.println("Welcome to Tic Tac Toe");
        System.out.println("Enter row and column (0, 1, or 2)");
        System.out.println();

        while (!gameOver) {

            System.out.println("Current Board:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }

            int row, col;

            while (true) {
                System.out.println("Player " + player + " turn");
                System.out.print("Row: ");
                row = sc.nextInt();
                System.out.print("Column: ");
                col = sc.nextInt();

                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("Invalid position. Try again.");
                } else if (board[row][col] != '-') {
                    System.out.println("Cell already filled. Try again.");
                } else {
                    break;
                }
            }

            board[row][col] = player;
            moves++;

            for (int i = 0; i < 3; i++) {
                if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                    (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                    gameOver = true;
                }
            }

            if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
                (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
                gameOver = true;
            }

            if (gameOver) {
                System.out.println("Player " + player + " wins!");
                break;
            }

            if (moves == 9) {
                System.out.println("Game is a draw!");
                break;
            }

            if (player == 'X')
                player = 'O';
            else
                player = 'X';
        }

        sc.close();
    }
}
