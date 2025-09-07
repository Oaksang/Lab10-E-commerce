package Lib.DecoratorPattern;

import Lib.FactoryMethodPattern.Shipment;

public abstract class ShipmentDecorator implements Shipment{
    protected Shipment wrappedShipment;
    public ShipmentDecorator(Shipment shipment){
        this.wrappedShipment = shipment;
    }
}
