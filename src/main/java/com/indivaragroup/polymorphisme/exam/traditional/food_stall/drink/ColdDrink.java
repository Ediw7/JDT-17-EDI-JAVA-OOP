package com.indivaragroup.polymorphisme.exam.traditional.food_stall.drink;

public class ColdDrink extends Drink {

    public ColdDrink(String name, String beverageType, String flavor, String sweetness) {
        super(name, beverageType, flavor, sweetness);

        double tempPrice = 0;
        if (beverageType.equalsIgnoreCase("Kopi")) tempPrice = 5000;
        else if (beverageType.equalsIgnoreCase("Teh")) tempPrice = 4000;
        else tempPrice = 6000;

        if (!flavor.equalsIgnoreCase("Original")) tempPrice += 2000;

        tempPrice += 2000;

        if (sweetness.equalsIgnoreCase("Tawar")) tempPrice -= 1000;
        else if (sweetness.equalsIgnoreCase("Kurang Manis")) tempPrice -= 500;

        setPrice(tempPrice);
    }
}