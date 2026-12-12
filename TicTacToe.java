import java.util.Scanner;

public class TicTacToe {
    static char winner(char[] b) {
        int[][] lines = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
        for (int[] line : lines) if (b[line[0]] != ' ' && b[line[0]] == b[line[1]] && b[line[1]] == b[line[2]]) return b[line[0]];
        return ' ';
    }
    static int minimax(char[] b, boolean maximizing) {
        char w = winner(b);
        if (w == 'O') return 10;
        if (w == 'X') return -10;
        boolean full = true; for (char c : b) if (c == ' ') full = false;
        if (full) return 0;
        int best = maximizing ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (int i = 0; i < 9; i++) if (b[i] == ' ') {
            b[i] = maximizing ? 'O' : 'X';
            int score = minimax(b, !maximizing);
            b[i] = ' ';
            best = maximizing ? Math.max(best, score) : Math.min(best, score);
        }
        return best;
    }
    static int bestMove(char[] b) {
        int best = Integer.MIN_VALUE, move = -1;
        for (int i = 0; i < 9; i++) if (b[i] == ' ') {
            b[i] = 'O'; int score = minimax(b, false); b[i] = ' ';
            if (score > best) { best = score; move = i; }
        }
        return move;
    }
    static void print(char[] b) { for (int r=0;r<3;r++) System.out.println(" " + b[r*3] + " | " + b[r*3+1] + " | " + b[r*3+2] + (r<2?"\n---+---+---":"")); }
    public static void main(String[] args) {
        char[] board = {' ',' ',' ',' ',' ',' ',' ',' ',' '}; Scanner in = new Scanner(System.in);
        System.out.println("TIC-TAC-TOE | You are X, computer is O. Enter 1-9.");
        while (winner(board) == ' ' && new String(board).contains(" ")) {
            print(board); System.out.print("Your move: ");
            if (!in.hasNextInt()) { System.out.println("Enter a number from 1 to 9."); in.next(); continue; }
            int n = in.nextInt() - 1;
            if (n < 0 || n > 8 || board[n] != ' ') { System.out.println("That square is unavailable."); continue; }
            board[n] = 'X'; if (winner(board) != ' ' || !new String(board).contains(" ")) break;
            int move = bestMove(board); board[move] = 'O';
        }
        print(board); char w = winner(board); System.out.println(w == ' ' ? "Draw." : w == 'X' ? "You win!" : "Computer wins.");
    }
}
