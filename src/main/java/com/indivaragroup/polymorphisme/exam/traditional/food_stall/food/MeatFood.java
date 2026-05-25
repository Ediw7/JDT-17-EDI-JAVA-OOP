package com.indivaragroup.polymorphisme.exam.traditional.food_stall.food;

public class MeatFood extends Food {

    public MeatFood(String name, String subCategory, String cookingMethod) {
        super(name, subCategory, cookingMethod);

        double tempPrice = 0;
        if (subCategory.equalsIgnoreCase("Sapi")) tempPrice = 20000;
        else if (subCategory.equalsIgnoreCase("Ayam")) tempPrice = 15000;
        else if (subCategory.equalsIgnoreCase("Ikan")) tempPrice = 12000;

        if (cookingMethod.equalsIgnoreCase("Goreng")) tempPrice += 2000;
        else if (cookingMethod.equalsIgnoreCase("Rebus")) tempPrice += 1000;

        setPrice(tempPrice); 
    }
}