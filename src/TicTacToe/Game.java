package TicTacToe;

import TicTacToe.model.Board;
import TicTacToe.model.Player;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Game {
    Board board;
    Queue<Player> playerQueue;
    Player winner;

    Game(Board board, List<Player> playerList) {
        this.board = board;
        playerQueue = new LinkedList<>();
        for (int i = 0; i < playerList.size(); i++) {
            playerQueue.add(playerList.get(i));
        }
        winner = null;
    }

    public void play() {
        if(playerQueue.size()<2) {
            System.out.println("InValid number of Players");
            return;
        }
        while (winner == null) {
            Player curPlayer = playerQueue.peek();
            System.out.println("Turn of player " + curPlayer.getId());
            board.printboard();
            int ocupiedcell = board.cellCount;
            if (ocupiedcell == board.size * board.size) {
                break;
            }

            System.out.println("Enter row and column :");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            int row = -1;
            int col = -1;
            boolean isValid = false;
            try {
                String[] inp = input.split(",");
                System.out.println(inp[0]);
                row = Integer.parseInt(inp[0]);
                col = Integer.parseInt(inp[1]);
                isValid = board.addPiece(curPlayer.getPiece(), row, col);
            } catch (Exception e) {
                System.out.println("Please try again, Block is out of range");
            }

            if (!isValid) {
                continue;
            }
            playerQueue.poll();
            playerQueue.add(curPlayer);
            boolean isWinner = board.checkWinner(curPlayer, row, col);
            if (isWinner) {
                winner = curPlayer;
                board.printboard();
                System.out.println("Winner is player " + curPlayer.getId());
            }
        }
        if (winner == null) System.out.println("Tie");
    }

}
