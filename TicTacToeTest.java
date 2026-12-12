public class TicTacToeTest {
    public static void main(String[] args) {
        char[] board = {'X','X',' ','O',' ',' ',' ','O',' '};
        if (TicTacToe.winner(board) != ' ') throw new AssertionError("Unexpected winner");
        int move = TicTacToe.bestMove(board);
        if (move != 2) throw new AssertionError("AI must block immediate loss, got " + move);
        char[] win = {'O','O',' ','X','X',' ',' ',' ',' '};
        if (TicTacToe.bestMove(win) != 2) throw new AssertionError("AI must take winning move");
        char[] done = {'X','X','X','O','O',' ',' ',' ',' '};
        if (TicTacToe.winner(done) != 'X') throw new AssertionError("Winner detection failed");
        System.out.println("All TicTacToe tests passed.");
    }
}
