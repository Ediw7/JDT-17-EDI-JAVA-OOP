package com.indivaragroup.polymorphisme.exam.traditional.food_stall;

import com.indivaragroup.polymorphisme.exam.traditional.food_stall.interfaces.StallOperations;
import com.indivaragroup.polymorphisme.exam.traditional.food_stall.food.*;
import com.indivaragroup.polymorphisme.exam.traditional.food_stall.drink.*;

public class TegalStallCatalog implements StallOperations {

    private final MenuItem[] menus = MenuData.getMenus();

    private void formatAndPrintItem(MenuItem item) {

        System.out.println(item.getName().toUpperCase());

        if (item instanceof Food) {

            Food food = (Food) item;

            String mainCategory =
                    (food instanceof MeatFood)
                            ? "DAGING"
                            : "GORENGAN";

            System.out.println(
                    "MAKANAN | "
                            + mainCategory
                            + " | "
                            + food.getSubCategory().toUpperCase()
                            + " | "
                            + food.getCookingMethod().toUpperCase()
            );

        } else if (item instanceof Drink) {

            Drink drink = (Drink) item;

            String tempCategory =
                    (drink instanceof HotDrink)
                            ? "PANAS"
                            : "DINGIN";

            System.out.println(
                    "MINUMAN | "
                            + tempCategory
                            + " | "
                            + drink.getBeverageType().toUpperCase()
                            + " | "
                            + drink.getFlavor().toUpperCase()
                            + " | "
                            + drink.getSweetness().toUpperCase()
            );
        }

        System.out.println("Rp " + item.getPrice() + "\n");
    }

    @Override
    public void displayAllMenu() {

        System.out.println("\n========== DAFTAR SEMUA MENU WARTEG ==========");

        for (MenuItem item : menus) {
            formatAndPrintItem(item);
        }
    }

    @Override
    public void displayFoodMenu() {

        System.out.println("\n========== KHUSUS MAKANAN ==========");

        for (MenuItem item : menus) {

            if (item instanceof Food) {
                formatAndPrintItem(item);
            }
        }
    }

    @Override
    public void displayDrinkMenu() {

        System.out.println("\n========== KHUSUS MINUMAN ==========");

        for (MenuItem item : menus) {

            if (item instanceof Drink) {
                formatAndPrintItem(item);
            }
        }
    }
}