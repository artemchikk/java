package adapter.impl;

import adapter.api.MetricPart;
import adapter.model.AmericanInchPart;

public class InchToMetricAdapter implements MetricPart {
    private static final double INCH_TO_MM = 25.4;
    private final AmericanInchPart americanPart;

    public InchToMetricAdapter(AmericanInchPart part) {
        this.americanPart = part;
    }

    @Override
    public double getDiameterInMillimeters() {
        return americanPart.getDiameterInInches() * INCH_TO_MM;
    }
}
