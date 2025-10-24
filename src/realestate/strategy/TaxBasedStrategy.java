package realestate.strategy;

public class TaxBasedStrategy implements PricingStrategy {
    private static final float TAX_RATE = 0.05f;

    @Override
    public float calculatePrice(float basePrice, float area) {
        final float marketValue;
        marketValue = basePrice + (area * 800.0f);
        float calculatedValue;
        calculatedValue = marketValue + (marketValue * TAX_RATE);
        return calculatedValue;
    }
}

