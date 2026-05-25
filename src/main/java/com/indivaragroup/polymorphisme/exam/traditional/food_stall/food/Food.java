package com.indivaragroup.polymorphisme.exam.traditional.food_stall.food;

import com.indivaragroup.polymorphisme.exam.traditional.food_stall.MenuItem;

public abstract class Food extends MenuItem {
    private String subCategory;
    private String cookingMethod;

    public Food(String name, String subCategory, String cookingMethod) {
        super(name);
        this.subCategory = subCategory;
        this.cookingMethod = cookingMethod;
    }

    public String getSubCategory() { return this.subCategory; }
    public String getCookingMethod() { return this.cookingMethod; }
}