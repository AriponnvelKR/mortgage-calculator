package com.mortgage.calculator;

import java.util.Scanner;

public class MortgageCalculator {

    public static double calculateEMI(double principal, double annualRate, int years) {
        double r = annualRate / 100 / 12;
        int n = years * 12;
        if (r == 0) return principal / n;
        return principal * r * Math.pow(1 + r, n) / (Math.pow(1 + r, n) - 1);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=============================");
        System.out.println("   MORTGAGE CALCULATOR");
        System.out.println("=============================");

        System.out.print("Enter home price (₹): ");
        double price = scanner.nextDouble();

        System.out.print("Enter down payment (₹): ");
        double down = scanner.nextDouble();

        System.out.print("Enter interest rate (%): ");
        double rate = scanner.nextDouble();

        System.out.print("Enter loan term (years): ");
        int years = scanner.nextInt();

        double principal = price - down;
        double emi = calculateEMI(principal, rate, years);
        double totalCost = emi * years * 12;
        double totalInterest = totalCost - principal;

        System.out.println("\n=============================");
        System.out.println("        RESULTS");
        System.out.println("=============================");
        System.out.printf("Loan Amount:     ₹%.2f%n", principal);
        System.out.printf("Monthly EMI:     ₹%.2f%n", emi);
        System.out.printf("Total Interest:  ₹%.2f%n", totalInterest);
        System.out.printf("Total Cost:      ₹%.2f%n", totalCost);

        System.out.println("\n=============================");
        System.out.println("   YEAR-BY-YEAR BREAKDOWN");
        System.out.println("=============================");
        System.out.printf("%-6s %-15s %-15s %-15s%n", "Year", "Principal", "Interest", "Balance");
        System.out.println("------------------------------------------------------");

        double balance = principal;
        double monthlyRate = rate / 100 / 12;

        for (int y = 1; y <= years; y++) {
            double yearlyPrincipal = 0;
            double yearlyInterest = 0;
            for (int m = 0; m < 12; m++) {
                double interestPart = balance * monthlyRate;
                double principalPart = emi - interestPart;
                yearlyInterest += interestPart;
                yearlyPrincipal += principalPart;
                balance -= principalPart;
            }
            System.out.printf("%-6d ₹%-14.2f ₹%-14.2f ₹%-14.2f%n",
                    y, yearlyPrincipal, yearlyInterest, Math.max(0, balance));
        }

        System.out.println("=============================");
        scanner.close();
    }
}