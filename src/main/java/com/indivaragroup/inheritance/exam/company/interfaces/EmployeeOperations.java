package com.indivaragroup.inheritance.exam.company.interfaces;

import com.indivaragroup.inheritance.exam.company.Employee;


public interface EmployeeOperations {
    void calculateLevelAndSalary(Employee emp);
    void printData(Employee emp);
}