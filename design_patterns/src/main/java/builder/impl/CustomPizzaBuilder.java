package builder.impl;

import builder.api.PizzaBuilder;
import builder.model.Pizza;

public class CustomPizzaBuilder implements PizzaBuilder {
    private final Pizza pizza = new Pizza();

    @Override
    public void buildDough() { pizza.setDough("Тонкое"); }

    @Override
    public void buildSauce() { pizza.setSauce("Томатный"); }

    @Override
    public void buildCheese() { pizza.setHasCheese(true); }

    @Override
    public Pizza getResult() { return pizza; }
}
