package com.indivaragroup.polymorphisme.exam.traditional.food_stall;

import com.indivaragroup.polymorphisme.exam.traditional.food_stall.food.*;
import com.indivaragroup.polymorphisme.exam.traditional.food_stall.drink.*;

public class MenuData {

    public static MenuItem[] getMenus() {

        return new MenuItem[]{

                new MeatFood("Ayam Rica-Rica", "Ayam", "Goreng"),
                new MeatFood("Opor Ayam Suwir", "Ayam", "Rebus"),
                new MeatFood("Lele Kriuk", "Ikan", "Goreng"),
                new MeatFood("Sop Daging Kuah", "Sapi", "Rebus"),
                new SnackFood("Tahu Kuning", "Tahu", "Rebus"),

                new HotDrink(
                        "Kopi Hitam Panas",
                        "Kopi",
                        "Original",
                        "Kurang Manis"
                ),

                new ColdDrink(
                        "Es Teh Lemon",
                        "Teh",
                        "Lemon",
                        "Manis"
                ),

                new ColdDrink(
                        "Es Susu Coklat",
                        "Susu",
                        "Coklat",
                        "Tawar"
                )
        };
    }
}