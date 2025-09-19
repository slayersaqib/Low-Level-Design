package coffeeMachine.Extra;

import coffeeMachine.Icoffee.BaseCoffee;

public class Cream implements Toppins{

    BaseCoffee obj;
    public Cream(BaseCoffee obj){
        this.obj = obj;
    }

    @Override
    public int cost() {
        return obj.cost() + 8;
    }
}
