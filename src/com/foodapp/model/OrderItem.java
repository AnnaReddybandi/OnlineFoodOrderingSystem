package com.foodapp.model;


public class OrderItem {


    private int itemId;

    private int orderId;

    private int foodId;

    private int quantity;

    private double itemTotal;



    public OrderItem() {

    }



    public OrderItem(int orderId,
                     int foodId,
                     int quantity,
                     double itemTotal) {


        this.orderId = orderId;

        this.foodId = foodId;

        this.quantity = quantity;

        this.itemTotal = itemTotal;

    }





    public int getItemId() {

        return itemId;

    }


    public void setItemId(int itemId) {

        this.itemId=itemId;

    }





    public int getOrderId() {

        return orderId;

    }


    public void setOrderId(int orderId) {

        this.orderId=orderId;

    }





    public int getFoodId() {

        return foodId;

    }


    public void setFoodId(int foodId) {

        this.foodId=foodId;

    }





    public int getQuantity() {

        return quantity;

    }


    public void setQuantity(int quantity) {

        this.quantity=quantity;

    }





    public double getItemTotal() {

        return itemTotal;

    }


    public void setItemTotal(double itemTotal) {

        this.itemTotal=itemTotal;

    }


}