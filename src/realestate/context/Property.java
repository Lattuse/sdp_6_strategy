package realestate.context;

import realestate.strategy.PricingStrategy;
import realestate.model.PropertyType;

public class Property {
    private String address;
    private float basePrice;
    private float area;
    private PropertyType type;
    private PricingStrategy pricingStrategy;

    public Property(String address, float basePrice, float area, PropertyType type) {
        this.address = address;
        this.basePrice = basePrice;
        this.area = area;
        this.type = type;
    }

    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
    }


    public void setAddress(String address) {
        this.address = address;
    }

    public void setBasePrice(float basePrice) {
        this.basePrice = basePrice;
    }

    public void setArea(float area) {
        this.area = area;
    }

    public void setType(PropertyType type) {
        this.type = type;
    }

    public float calculateFinalPrice() {
        if (pricingStrategy == null) {
            throw new IllegalStateException("Pricing strategy not set.");
        }
        return pricingStrategy.calculatePrice(basePrice, area);
    }

    @Override
    public String toString() {
        return String.format("Property{%s, %.2f m², base=%.2f}", type, area, basePrice);
    }

}

