package builder.director;

import builder.api.PizzaBuilder;

public class Chef {
    public void makePizza(PizzaBuilder builder) {
        builder.buildDough();
        builder.buildSauce();
        builder.buildCheese();
    }
}
