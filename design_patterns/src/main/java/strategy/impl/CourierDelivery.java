package strategy.impl;

import strategy.api.DeliveryStrategy;

public class CourierDelivery implements DeliveryStrategy {
    private static final double COURIER_FEE = 150.0;

    @Override
    public double calculatePrice(double baseCost) {
        return baseCost + COURIER_FEE;
    }
}
