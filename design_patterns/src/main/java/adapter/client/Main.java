package adapter.client;

import adapter.api.MetricPart;
import adapter.impl.InchToMetricAdapter;
import adapter.model.AmericanInchPart;

public class Main {
    public static void main(String[] args) {
        AmericanInchPart importedPart = new AmericanInchPart();
        MetricPart adaptedPart = new InchToMetricAdapter(importedPart);

        System.out.println("Американская деталь под европейский стандарт.");
        System.out.println("Диаметр в мм: " + adaptedPart.getDiameterInMillimeters());
    }
}
