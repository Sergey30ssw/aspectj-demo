package com.example;

import com.example.model.Employee;
import com.example.service.CalculatorService;

public class Main {
    public static void main(String[] args) {
        CalculatorService calculator = new CalculatorService();

        // Тестирование CalculatorService
        System.out.println("--- Testing CalculatorService ---");
        System.out.println("5 + 3 = " + calculator.calculate(5, 3, "+"));
        System.out.println("10 / 2 = " + calculator.calculate(10, 2, "/"));

        try {
            System.out.println("10 / 0 = " + calculator.calculate(10, 0, "/"));
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        // Тестирование Employee
        System.out.println("\n--- Testing Employee ---");
        Employee emp = new Employee("John Doe", 30);
        System.out.println("Employee name: " + emp.getName());
    }
}