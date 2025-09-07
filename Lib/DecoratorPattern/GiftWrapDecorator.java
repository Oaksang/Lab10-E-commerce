package Lib.DecoratorPattern;

import Lib.FactoryMethodPattern.Shipment;

public class GiftWrapDecorator extends ShipmentDecorator {
    public GiftWrapDecorator(Shipment shipment){
        super(shipment);
    }
    @Override
    public String getInfo() {
        return wrappedShipment.getInfo() + " + Gift Wrapped";
    }

    @Override
    public double getCost() {
          return wrappedShipment.getCost() + 50;
    }
    
}
