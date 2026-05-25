package com.indivaragroup.inheritance.exam.company.logic;

import com.indivaragroup.inheritance.exam.company.*;
import com.indivaragroup.inheritance.exam.company.exception.*;
import com.indivaragroup.inheritance.exam.company.interfaces.EmployeeOperations;

import java.util.InputMismatchException;
import java.util.Scanner;

public class RegistrationService {

    public void start() {
        Scanner scanner = new Scanner(System.in);
        EmployeeOperations logic = new EmployeeLogic();
        ManagementEmployee headHr = new ManagementEmployee("Pak Budi", 45);

        System.out.println("=========================================");
        System.out.println("      PORTAL PENDAFTARAN KARYAWAN        ");
        System.out.println("=========================================\n");

        try {
            System.out.print("Masukkan Nama Lengkap  : ");
            String name = scanner.nextLine();

            System.out.print("Masukkan Umur          : ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Masukkan Role Dilamar  : ");
            String role = scanner.nextLine();

            System.out.println("\nMemproses validasi data menggunakan Reflection...");


            RegistrationData data = new RegistrationData(name, age, role);
            EmployeeValidator.validateUsingReflection(data);

            System.out.println("-----------------------------------------");
            System.out.println("[SUKSES] Validasi Lolos! Memasukkan ke sistem HRD...\n");


            Employee emp;
            if (age <= 25) {
                emp = new JuniorEmployee(name, age);
            } else {
                emp = new SeniorEmployee(name, age);
            }

            logic.calculateLevelAndSalary(emp);
            logic.printData(emp);
            headHr.processRetirement(emp);

        } catch (RegistrationException e) {
            System.out.println("\n[GAGAL] Pendaftaran ditolak: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("\n[SYSTEM ERROR] Input tidak valid! Umur harus berupa angka.");
        } finally {
            scanner.close();
            System.out.println("\nSistem Pendaftaran Ditutup.");
        }
    }
}