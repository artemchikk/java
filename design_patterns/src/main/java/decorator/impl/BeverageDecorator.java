package decorator.impl;

import decorator.api.Beverage;

public abstract class BeverageDecorator implements Beverage {
    protected final Beverage decoratedBeverage;

    protected BeverageDecorator(Beverage beverage) {
        this.decoratedBeverage = beverage;
    }

    @Override
    public String getDescription() { return decoratedBeverage.getDescription(); }

    @Override
    public double getCost() { return decoratedBeverage.getCost(); }
}
