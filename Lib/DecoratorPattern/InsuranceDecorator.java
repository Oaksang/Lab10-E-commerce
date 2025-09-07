package Lib.DecoratorPattern;

import Lib.DataModels.Order;
import Lib.FactoryMethodPattern.Shipment;


public class InsuranceDecorator extends ShipmentDecorator{
    private final Order order;
    public InsuranceDecorator(Shipment shipment, Order order) {
        super(shipment);
        this.order = order;
    }
        

    @Override
    public String getInfo() {
        return wrappedShipment.getInfo() + " + Insurance";   
    }

    @Override
    public double getCost() {
        return wrappedShipment.getCost() + order.getTotalPrice() * 0.1 ;
    }
    
}
