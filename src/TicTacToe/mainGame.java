package TicTacToe;

import TicTacToe.model.Board;
import TicTacToe.model.Piece;
import TicTacToe.model.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class mainGame {
    public static void main(String[] args) {
        Board b = new Board(3
        );
        Scanner sc = new Scanner(System.in);
        List<Player> playerList = new ArrayList<>();
        Piece[] order = {Piece.PIECE_O, Piece.PIECE_X, Piece.PIECE_Y, Piece.PIECE_A, Piece.PIECE_B};

        System.out.println("Please enter number of players atleast 2 , max 5");

        int cnt=1;
        int maxi = sc.nextInt();
        if(maxi>5) {
            System.out.println("Max Limit reached for Players");
            return;
        }
        while(cnt<=maxi){
            Player p = new Player(cnt, order[cnt-1]);
            playerList.add(p);
            cnt++;
        }
        Game game = new Game(b, playerList);

        game.play();
    }
}
