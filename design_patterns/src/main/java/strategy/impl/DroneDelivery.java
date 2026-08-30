package strategy.impl;

import strategy.api.DeliveryStrategy;

public class DroneDelivery implements DeliveryStrategy {
    private static final double DRONE_MULTIPLIER = 1.5;

    @Override
    public double calculatePrice(double baseCost) {
        return baseCost * DRONE_MULTIPLIER;
    }
}
