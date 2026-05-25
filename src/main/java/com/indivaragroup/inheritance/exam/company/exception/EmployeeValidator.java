package com.indivaragroup.inheritance.exam.company.exception;

import java.lang.reflect.Field;

public class EmployeeValidator {
    public static void validateUsingReflection(Object targetObj) throws RegistrationException {
        try {
            Class<?> clazz = targetObj.getClass();


            Field nameField = clazz.getDeclaredField("name");
            nameField.setAccessible(true);
            String name = (String) nameField.get(targetObj);

            Field ageField = clazz.getDeclaredField("age");
            ageField.setAccessible(true);
            int age = (int) ageField.get(targetObj);

            Field roleField = clazz.getDeclaredField("role");
            roleField.setAccessible(true);
            String role = (String) roleField.get(targetObj);

            if (name == null || name.trim().length() < 5) throw new RegistrationException("Nama minimal 5 karakter!");
            if (role == null || role.trim().isEmpty()) throw new RegistrationException("Role tidak boleh kosong!");
            if (role.equalsIgnoreCase("Java Developer") && age < 20) throw new RegistrationException("Java Dev minimal 20 tahun!");
            if (age < 20 || age > 35) throw new RegistrationException("Umur harus 20-35 tahun!");

        } catch (Exception e) {
            throw new RegistrationException("Validasi gagal: " + e.getMessage());
        }
    }
}