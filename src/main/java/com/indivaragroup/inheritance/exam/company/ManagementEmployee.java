package com.indivaragroup.inheritance.exam.company;

public class ManagementEmployee extends Employee {


    public ManagementEmployee(String name, int age) {
        super(name, age);
    }

    public void processRetirement(Employee targetEmployee) {
        if (targetEmployee.age > 55) {
            System.out.println("ACTION BY HEAD HR (" + this.name + "): Process retirement for " +
                    targetEmployee.name + " because they are " + targetEmployee.age + " years old!\n");
        }
    }
}