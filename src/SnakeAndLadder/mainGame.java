package SnakeAndLadder;

import SnakeAndLadder.Model.Board;
import SnakeAndLadder.Model.BoardEntity;
import SnakeAndLadder.Model.Dice;
import SnakeAndLadder.Model.Player;
import SnakeAndLadder.Model.Snake;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class mainGame {
    public static void main(String[] args) {
        BoardEntity snake1 = new Snake(99, 7);
        BoardEntity snake2 = new Snake(95, 82);
        BoardEntity snake3 = new Snake(89, 67);
        BoardEntity snake4 = new Snake(76, 63);
        BoardEntity snake5 = new Snake(59, 46);
        BoardEntity snake6 = new Snake(73, 12);
        BoardEntity snake7 = new Snake(35, 5);
        BoardEntity snake8 = new Snake(24, 8);

        BoardEntity ladder1 = new Snake(87, 93);
        BoardEntity ladder2 = new Snake(70, 90);
        BoardEntity ladder3 = new Snake(2, 23);
        BoardEntity ladder4 = new Snake(7, 29);
        BoardEntity ladder5 = new Snake(28, 77);
        BoardEntity ladder6 = new Snake(21, 41);


        List<BoardEntity> snakeAndLadder = new ArrayList<>();
        snakeAndLadder.add(snake1);
        snakeAndLadder.add(snake2);
        snakeAndLadder.add(snake3);
        snakeAndLadder.add(snake4);
        snakeAndLadder.add(snake5);
        snakeAndLadder.add(snake6);
        snakeAndLadder.add(snake7);
        snakeAndLadder.add(snake8);
        snakeAndLadder.add(ladder1);
        snakeAndLadder.add(ladder2);
        snakeAndLadder.add(ladder3);
        snakeAndLadder.add(ladder4);
        snakeAndLadder.add(ladder5);
        snakeAndLadder.add(ladder6);


        //System.out.println("Please Enter the Board size");
        Scanner sc = new Scanner(System.in);
        //int size = sc.nextInt();
        Board board = new Board(100, snakeAndLadder);
        board.print();
        System.out.println("Please Enter the number of Player");
        int numPlayer = sc.nextInt();
        int cnt = 1;
        List<Player> listPlayer = new ArrayList<>();
        while (cnt <= numPlayer) {
            Player p = new Player(0, cnt);
            listPlayer.add(p);
            cnt++;
        }
        System.out.println("Please Enter the maximum value of Dice");
        int maxi = sc.nextInt();
        Dice dice = new Dice(maxi);
        Game game = new Game(listPlayer, board, dice);

        game.play();
    }
}
