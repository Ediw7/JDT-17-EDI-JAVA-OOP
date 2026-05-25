package com.indivaragroup.polymorphisme.exam.traditional.food_stall.food;

public class SnackFood extends Food {

    public SnackFood(String name, String subCategory, String cookingMethod) {
        super(name, subCategory, cookingMethod);

        double tempPrice = 0;
        if (subCategory.equalsIgnoreCase("Bakwan") || subCategory.equalsIgnoreCase("Tahu")) {
            tempPrice = 3000;
        }

        if (cookingMethod.equalsIgnoreCase("Goreng")) tempPrice += 1000;
        else if (cookingMethod.equalsIgnoreCase("Rebus")) tempPrice += 500;

        setPrice(tempPrice);
    }
}