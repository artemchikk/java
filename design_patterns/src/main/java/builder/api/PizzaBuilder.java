package builder.api;

import builder.model.Pizza;

public interface PizzaBuilder {
    void buildDough();
    void buildSauce();
    void buildCheese();
    Pizza getResult();
}
