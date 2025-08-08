package com.masai.enums;


public class Order {
    int orderId;
    OrderStatus status;

    public Order(int id, OrderStatus status)
    {
        this.orderId = id;
        this.status = status;
    }


    public void printStatus()
    {
        System.out.println("Order ID: " + orderId + " is "  + status);
    }


}
