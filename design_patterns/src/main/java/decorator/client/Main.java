package decorator.client;

import decorator.api.Beverage;
import decorator.impl.Espresso;
import decorator.impl.MilkDecorator;

public class Main {
    public static void main(String[] args) {
        Beverage coffee = new Espresso();
        Beverage cappuccino = new MilkDecorator(coffee);

        System.out.println("Напиток: " + cappuccino.getDescription());
        System.out.println("Цена: " + cappuccino.getCost() + " руб.");
    }
}
