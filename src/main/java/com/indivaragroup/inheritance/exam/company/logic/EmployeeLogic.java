package com.indivaragroup.inheritance.exam.company.logic;

import com.indivaragroup.inheritance.exam.company.Employee;
import com.indivaragroup.inheritance.exam.company.interfaces.EmployeeOperations;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class EmployeeLogic implements EmployeeOperations {

    @Override
    public void calculateLevelAndSalary(Employee emp) {
        if (emp.age >= 20 && emp.age <= 25) {
            emp.position = "JUNIOR";
            emp.salary = new BigDecimal("5000000");

        } else if (emp.age > 25 && emp.age <= 35) {
            emp.position = "MIDDLE TO SENIOR";
            emp.salary = new BigDecimal("10000000");

        } else if (emp.age > 55) {
            emp.position = "RETIRED";
            emp.salary = new BigDecimal("0");
        }
    }

    @Override
    public void printData(Employee emp) {
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.println("=== PT JDT 17 MAJU SEJAHTERA MANDIRI ===");
        System.out.println("Name      : " + emp.name);
        System.out.println("Age       : " + emp.age + " years");
        System.out.println("Position  : " + emp.position);
        System.out.println("Salary    : Rp " + df.format(emp.salary));
        System.out.println("========================================\n");
    }
}