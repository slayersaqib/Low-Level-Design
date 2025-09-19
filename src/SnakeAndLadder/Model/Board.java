package SnakeAndLadder.Model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    Map<Integer, Integer> snakeAndLadder;
    private final int cell;

    public Board(int cell, List<BoardEntity> listEntity) {
        this.cell = cell;
        snakeAndLadder = new HashMap<>();
        for (int i = 0; i < listEntity.size(); i++) {
            BoardEntity be = listEntity.get(i);
            snakeAndLadder.put(be.getStart(), be.getEnd());
        }
    }

    public boolean isValidMove(int newPos) {
        return newPos <= cell;
    }

    public int getCell() {
        return cell;
    }

    public int ladderOrSnake(int newPos) {
        int val = snakeAndLadder.getOrDefault(newPos, -1);
        return val;
    }

    public void print() {
        for (Map.Entry<Integer, Integer> map : snakeAndLadder.entrySet()) {
            int key = map.getKey();
            int val = map.getValue();
            if (key < val) System.out.println("Ladder  starting from " + key + "to " + val);
            else System.out.println("Snake starting from " + key + "to " + val);
        }
    }
}
