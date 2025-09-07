package Lib.FactoryMethodPattern;

public class ShipmentFactory {
    public Shipment createShipment(String type){
        if (type == null) {
            throw new IllegalArgumentException("type can't null");
        }
        String N = type.trim().toUpperCase();

        if ( N.equals("STANDARD") ) {
            return new StandardShipment();
        } else if ( N.equals("EXPRESS") ) {
            return new ExpressShipment();
        }
        throw new IllegalArgumentException("Unknown type: " + type);
    }
}

