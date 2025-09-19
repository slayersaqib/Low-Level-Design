package coffeeMachine.Extra;

import coffeeMachine.Icoffee.BaseCoffee;

public class Sugar implements Toppins{
    BaseCoffee obj;
    public Sugar(BaseCoffee obj){
        this.obj = obj;
    }
    @Override
    public int cost(){
        return obj.cost() + 10;
    }
}
