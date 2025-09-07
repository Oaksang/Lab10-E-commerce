package Lib.StrategyPattern;

import Lib.DataModels.Order;

public class PercentageDiscount implements DiscountStrategy{
    private final double percentage;
    public PercentageDiscount(double percentage) {
    if (percentage >= 0 && percentage <= 100) {
        this.percentage = percentage; 
    }
    else {
        throw new RuntimeException("Percentage must be between 0 and 100");
    }
}   
   @Override
    public double applyDiscount(Order order) {
     if (order == null) { throw new NullPointerException("Order = null"); }
    double S = order.getTotalPrice();
    double discount = S * ( percentage / 100.0 );
    double finalPrice = S - discount;
    if ( finalPrice < 0 ) {
        return 0.0;
    }
    return finalPrice;
    }
}
