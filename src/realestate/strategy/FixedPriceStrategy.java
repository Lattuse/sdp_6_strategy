package realestate.strategy;

public class FixedPriceStrategy implements PricingStrategy {
    @Override
    public float calculatePrice(float basePrice,float area) {
        return basePrice;
    }
}


