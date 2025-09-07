package Lib.ObserverPattern;

import java.util.ArrayList;
import java.util.List;

import Lib.DataModels.Order;

public class OrderProcessor {
    private final List<OrderObserver> observers = new ArrayList<>();
    public void register(OrderObserver observer){
        observers.add(observer);
    }
    public void unregister(OrderObserver observer){
        observers.remove(observer);

    }
    public void processOrder(Order order){
        System.out.println("Order " + order.orderId() + " processed");

        for (OrderObserver obs : observers) {
            obs.update(order);
        }
    }
}
