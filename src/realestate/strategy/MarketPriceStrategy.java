package realestate.strategy;

public class MarketPriceStrategy implements PricingStrategy {
    private static final float PRICE_PER_SQUARE_METER = 1200.0f;

    @Override
    public float calculatePrice(float basePrice, float area) {
        float calculatedValue;
        calculatedValue = area * PRICE_PER_SQUARE_METER;
        return calculatedValue;
    }
}


