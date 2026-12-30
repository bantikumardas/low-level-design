package DesignInterviewProblem.ParkingSystem.Factory;

import DesignInterviewProblem.ParkingSystem.Strategy.Pricing.EventBasedPricing;
import DesignInterviewProblem.ParkingSystem.Strategy.Pricing.PricingStrategy;
import DesignInterviewProblem.ParkingSystem.Strategy.Pricing.TimeBasedPricing;

import javax.smartcardio.Card;

public class PricingStrategyFactory {
    public static PricingStrategy createPricingStrategy(String strategyType) {
        return switch (strategyType){
            case "TIME_BASED"-> new TimeBasedPricing();
            case "EVENT_BASED"-> new EventBasedPricing();
            default -> throw new IllegalStateException("Unexpected value: " + strategyType);
        };
    }
}
