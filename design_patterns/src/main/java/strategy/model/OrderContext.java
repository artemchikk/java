package strategy.model;

import strategy.api.DeliveryStrategy;

public class OrderContext {
    private DeliveryStrategy strategy;

    public void setDeliveryStrategy(DeliveryStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculateTotal(double baseCost) {
        if (strategy == null) {
            throw new IllegalStateException("Способ доставки не выбран");
        }
        return strategy.calculatePrice(baseCost);
    }
}
