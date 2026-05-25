package com.indivaragroup.polymorphisme.exam.traditional.food_stall.drink;

import com.indivaragroup.polymorphisme.exam.traditional.food_stall.MenuItem;

public abstract class Drink extends MenuItem {
    private String beverageType;
    private String flavor;
    private String sweetness;

    public Drink(String name, String beverageType, String flavor, String sweetness) {
        super(name);
        this.beverageType = beverageType;
        this.flavor = flavor;
        this.sweetness = sweetness;
    }

    public String getBeverageType() { return this.beverageType; }
    public String getFlavor() { return this.flavor; }
    public String getSweetness() { return this.sweetness; }
}