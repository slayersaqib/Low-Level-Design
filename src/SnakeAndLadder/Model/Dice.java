package SnakeAndLadder.Model;

public class Dice {
    private int maximumValue;

    public Dice(int maximumValue){
        this.maximumValue = maximumValue;
    }

    public int getMaximumValue() {
        return maximumValue;
    }

    public int rollDice(){
        int value = (int)(Math.random()*maximumValue) + 1;
        return value;
    }
}
