package SnakeAndLadder.Model;

public class Player {
    private int position;
    private int id;

    public int getId() {
        return id;
    }

    public Player(int position, int id){
        this.position = position;
        this.id = id;
    }
    public int getPosition(){
        return position;
    }
    public void setPosition(int value){
        this.position = value;
    }
}