package Lib.StrategyPattern;

import Lib.DataModels.Order;

public class FixedDiscount implements DiscountStrategy {
private final double amount;
    public FixedDiscount(double amount) {
    if (amount >= 0 ) {
        this.amount = amount; 
    }
    else {
        throw new RuntimeException("Discount amount must be Non-negative");
    }
}   
    @Override
    public double applyDiscount(Order order) {
     if (order == null) { throw new NullPointerException("Order = null"); }
    double S = order.getTotalPrice();
    double finalPrice = S - amount ;
    if ( finalPrice < 0 ) {
        return 0.0;
    }
    return finalPrice;
    }
}
