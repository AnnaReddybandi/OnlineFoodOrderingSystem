package com.foodapp.model;


public class Menu {


    private int foodId;

    private String foodName;

    private String category;

    private double price;

    private String availability;



    public Menu() {

    }



    // Constructor for adding food

    public Menu(String foodName,
                String category,
                double price,
                String availability) {


        this.foodName = foodName;

        this.category = category;

        this.price = price;

        this.availability = availability;

    }





    public Menu(int foodId,
                String foodName,
                String category,
                double price,
                String availability) {


        this.foodId = foodId;

        this.foodName = foodName;

        this.category = category;

        this.price = price;

        this.availability = availability;

    }




    public int getFoodId() {

        return foodId;

    }


    public void setFoodId(int foodId) {

        this.foodId = foodId;

    }




    public String getFoodName() {

        return foodName;

    }


    public void setFoodName(String foodName) {

        this.foodName = foodName;

    }





    public String getCategory() {

        return category;

    }


    public void setCategory(String category) {

        this.category = category;

    }





    public double getPrice() {

        return price;

    }


    public void setPrice(double price) {

        this.price = price;

    }





    public String getAvailability() {

        return availability;

    }


    public void setAvailability(String availability) {

        this.availability = availability;

    }


}