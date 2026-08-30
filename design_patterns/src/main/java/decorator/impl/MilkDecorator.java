package decorator.impl;

import decorator.api.Beverage;

public class MilkDecorator extends BeverageDecorator {
    private static final double MILK_COST = 40.0;

    public MilkDecorator(Beverage beverage) { super(beverage); }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Молоко";
    }

    @Override
    public double getCost() {
        return super.getCost() + MILK_COST;
    }
}
