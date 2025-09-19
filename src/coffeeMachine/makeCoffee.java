package coffeeMachine;

import coffeeMachine.Extra.Cream;
import coffeeMachine.Extra.Sugar;
import coffeeMachine.Icoffee.BaseCoffee;
import coffeeMachine.Icoffee.Cappacino;
import coffeeMachine.Icoffee.Latte;

public class makeCoffee {
    public static void main(String[] args) {
        BaseCoffee coffee = new Cream(new Sugar(new Cream(new Latte())));
        System.out.println(coffee.cost());
    }
}
