package com.indivaragroup;

import com.indivaragroup.inheritance.exam.company.logic.RegistrationService;

import com.indivaragroup.polymorphisme.exam.traditional.food_stall.TegalStallCatalog;
import com.indivaragroup.polymorphisme.exam.traditional.food_stall.interfaces.StallOperations;
import com.indivaragroup.polymorphisme.exam.traditional.food_stall.food.*;
import com.indivaragroup.polymorphisme.exam.traditional.food_stall.drink.*;

public class Main {
    public static void main(String[] args) {

        // PROGRAM 1: SISTEM VALIDASI REGISTRASI
        RegistrationService app = new RegistrationService();
        app.start();
        System.out.println("\n\n");


        // PROGRAM 2: SISTEM KATALOG WARTEG 
        StallOperations wartegCatalog = new TegalStallCatalog();
        wartegCatalog.displayAllMenu();
//        wartegCatalog.displayFoodMenu();
//        wartegCatalog.displayDrinkMenu();
        System.out.println("\n\n");


    }
}