package Lib.StrategyPattern;

import Lib.DataModels.Order;

public class OrderCalculator {
    public double calculateFinalPrice(Order order, DiscountStrategy strategy){

        if (order == null || strategy == null) {
            throw new NullPointerException("Order or Strategy = null");
        }  
            double finalPrice = strategy.applyDiscount(order);

        if (finalPrice < 0) {
            return 0.0 ;
        } else {
            return finalPrice;
        }
    }
}
