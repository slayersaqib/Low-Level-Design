package TicTacToe.model;

public class Board {
    public int size;
    public int cellCount;
    Piece[][] board;

    public Board(int size) {
        this.size = size;
        board = new Piece[size][size];
        cellCount = 0;
    }

    public boolean addPiece(Piece piece, int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            System.out.println("Please try again, Block is out of range");
            return false;
        }
        if (board[row][col] != null) {
            System.out.println("Please try again, Block is occupied");
            return false;
        }
        board[row][col] = piece;
        cellCount++;
        return true;
    }

    public void printboard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) System.out.print("   ");
                else if (board[i][j] == Piece.PIECE_O) System.out.print(" O ");
                else if(board[i][j] == Piece.PIECE_X) System.out.print(" X ");
                else if(board[i][j] == Piece.PIECE_Y) System.out.print(" Y ");
                if (j != size - 1) System.out.print("|");
            }
            System.out.println();
            if (i != size - 1) System.out.println("--- --- ---");
        }
    }

    public boolean checkWinner(Player player, int row, int col) {
        int cnt = 0;
        for (int i = 0; i < size; i++) {
            if (board[row][i] == player.getPiece()) cnt++;
            else break;
        }
        if (cnt == size) return true;

        cnt = 0;
        for (int i = 0; i < size; i++) {
            if (board[i][col] == player.getPiece()) cnt++;
            else break;
        }
        if (cnt == size) return true;

        // checking diagnols;
        cnt = 0;
        int i = 0, j = 0;
        while (i < size && j < size) {
            if (board[i][j] == player.getPiece()) {
                cnt++;
                i++;
                j++;
            } else break;
        }
        if (cnt == size) return true;

        cnt = 0;
        i = 0;
        j = size - 1;
        while (i < size && j >= 0) {
            if (board[i][j] == player.getPiece()) {
                cnt++;
                i++;
                j--;
            } else break;
        }
        return cnt == size;
    }
}
