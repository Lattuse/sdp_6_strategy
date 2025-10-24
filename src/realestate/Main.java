package realestate;

import realestate.context.Property;
import realestate.model.PropertyType;
import realestate.strategy.*;

public class Main {
    public static void main(String[] args) {
        Property apartment = new Property("Almaty, Dostyk Ave", 50000f, 60f, PropertyType.APARTMENT);
        Property house = new Property("Astana, Esil District", 80000f, 120f, PropertyType.HOUSE);

        apartment.setPricingStrategy(new FixedPriceStrategy());
        house.setPricingStrategy(new MarketPriceStrategy());

        String apart_output = "Fixed Price: " + apartment.calculateFinalPrice();
        System.out.println(apartment);
        System.out.println(apart_output);
        System.out.println();

        String house_output = "Market Price: " + house.calculateFinalPrice();
        System.out.println(house);
        System.out.println(house_output);

        house.setPricingStrategy(new TaxBasedStrategy());
        String house_taxed_output = "Tax-based Price: " + house.calculateFinalPrice();
        System.out.println(house_taxed_output);
    }
}

