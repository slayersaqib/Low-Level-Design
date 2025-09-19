package SnakeAndLadder;

import SnakeAndLadder.Enum.GameStatus;
import SnakeAndLadder.Model.Board;
import SnakeAndLadder.Model.Dice;
import SnakeAndLadder.Model.Player;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Game {
    Queue<Player> playerQueue;
    Board board;
    Dice dice;
    Player winner;
    GameStatus status;
    List<Player> listPlayers;

    public Game(List<Player> players, Board board, Dice dice) {
        this.listPlayers = players;
        this.playerQueue = new LinkedList<>();
        for (int i = 0; i < players.size(); i++) {
            playerQueue.add(players.get(i));
        }
        this.board = board;
        this.dice = dice;
        this.status = GameStatus.NOT_STARTED;
    }

    public void play() {
        //System.out.println(playerQueue.size());
        if (playerQueue.size() < 2) {
            System.out.println("Not able to play, Less number of Players");
            return;
        }

        this.status = GameStatus.RUNNING;

        while (status == GameStatus.RUNNING) {
            for (int i = 0; i < listPlayers.size(); i++) {
                Player player = listPlayers.get(i);
                System.out.println("Player : " + player.getId() + " position is " + player.getPosition());
            }
            Player curPlayer = playerQueue.peek();
            System.out.println("Roll the Dice : Player " + curPlayer.getId() + " Please press any key ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            int value = dice.rollDice();
            System.out.println("The value of Dice is " + value);
            int newPositon = curPlayer.getPosition() + value;
            boolean isValidMove = board.isValidMove(newPositon);
            if (!isValidMove) {
                System.out.println("Not a Valid move, Next Player turn");
                playerQueue.poll();
                playerQueue.add(curPlayer);
                continue;

            }
            int possibleLadderOrSnake = board.ladderOrSnake(newPositon);
            if (possibleLadderOrSnake != -1) {
                newPositon = possibleLadderOrSnake;
                if (newPositon < curPlayer.getPosition()) System.out.println("Oops, You bite by the snake ");
                if (newPositon > curPlayer.getPosition()) System.out.println("Wow, You climb the ladder ");
            }

            if (newPositon == board.getCell()) {
                System.out.println("Winner is Player : " + curPlayer.getId());
                status = GameStatus.FINISHED;
                break;
            }

            curPlayer.setPosition(newPositon);
            System.out.println("New Positin of Player : " + curPlayer.getId() + " is " + curPlayer.getPosition());
            if (value != dice.getMaximumValue()) {
                playerQueue.poll();
                playerQueue.add(curPlayer);
            } else {
                System.out.println("Hurray, Player " + curPlayer.getId() + " got another chance");
            }

        }

        System.out.println("SnakeAndLadder.Game Over");
    }

}
