package builder.client;

import builder.api.PizzaBuilder;
import builder.director.Chef;
import builder.impl.CustomPizzaBuilder;
import builder.model.Pizza;

public class Main {
    public static void main(String[] args) {
        Chef chef = new Chef();
        PizzaBuilder builder = new CustomPizzaBuilder();

        chef.makePizza(builder);
        Pizza pizza = builder.getResult();

        System.out.println("Пицца: " + pizza);
    }
}
