package com.indivaragroup.inheritance.exam.company;

import java.math.BigDecimal;

public abstract class Employee {
    public String name;
    public int age;
    public String position;
    public BigDecimal salary;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
        this.position = "UNDEFINED";
        this.salary = new BigDecimal("0");
    }
}