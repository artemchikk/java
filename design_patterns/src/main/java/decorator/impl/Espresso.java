package decorator.impl;

import decorator.api.Beverage;

public class Espresso implements Beverage {
    private static final double BASE_COST = 100.0;

    @Override
    public String getDescription() { return "Эспрессо"; }

    @Override
    public double getCost() { return BASE_COST; }
}
