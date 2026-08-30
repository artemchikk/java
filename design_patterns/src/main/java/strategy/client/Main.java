package strategy.client;

import strategy.impl.CourierDelivery;
import strategy.impl.DroneDelivery;
import strategy.model.OrderContext;

public class Main {
    public static void main(String[] args) {
        OrderContext order = new OrderContext();
        double foodCost = 500.0;

        order.setDeliveryStrategy(new CourierDelivery());
        System.out.println("Курьером: " + order.calculateTotal(foodCost));

        order.setDeliveryStrategy(new DroneDelivery());
        System.out.println("Дроном: " + order.calculateTotal(foodCost));
    }
}