package com.indivaragroup.polymorphisme.exam.traditional.food_stall;

public abstract class MenuItem {
    private String name;
    private double price;

    public MenuItem(String name) {
        this.name = name;
        this.price = 0.0;
    }


    public String getName() { return this.name; }
    public double getPrice() { return this.price; }

    protected void setPrice(double price) { this.price = price; }
}