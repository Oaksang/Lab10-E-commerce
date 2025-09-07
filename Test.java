import java.util.List;

import Lib.DataModels.*;
import Lib.StrategyPattern.*;
import Lib.FactoryMethodPattern.*;
import Lib.DecoratorPattern.*;
import Lib.ObserverPattern.*;
public class Test {
    public static void main(String[] args) {
        // 1. Create product and Order
        Product l1 = new Product("L1", "Computer", 25000);
        Product l2 = new Product("L2", "Headphone", 250);
        Order order = new Order("O-001",List.of(l1,l2),"kasidet.lee@ku.th");

        // 2. Calculate Strategy
        OrderCalculator calculator = new OrderCalculator();
        DiscountStrategy percent = new PercentageDiscount(10); // ลด 10%
        DiscountStrategy fixed = new FixedDiscount(2000); // ลด 2k

        double pricePercent = calculator.calculateFinalPrice(order, percent);
        double priceFixed = calculator.calculateFinalPrice(order, fixed);

        System.out.println("Price with 10% discount : "+ pricePercent);
        System.out.println("Price with 2000 fixed discound : "+priceFixed);
        

        // 3. Use Factory Create Delivery
        ShipmentFactory factory = new ShipmentFactory();
        Shipment shipment = factory.createShipment("STANDARD");

        // 4. Service
        shipment = new GiftWrapDecorator(shipment);
        shipment = new InsuranceDecorator(shipment, order);

        // 5. Sum
        System.out.println("Shipment info : " + shipment.getInfo());
        System.out.println("Total cost : "+shipment.getCost()); 

        double finalCost = pricePercent + shipment.getCost();
        System.out.println("Final Total : " + finalCost );

        // 6. Finish
        OrderProcessor processor = new OrderProcessor();
        processor.register(new InventoryService());
        processor.register(new EmailService());
        
        processor.processOrder(order);
    }

}
