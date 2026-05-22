package com.day2pro2ass.models;



public class AdminStaff extends Staff {

    private double baseSalary;
    private int overtimeHours;
    private double hourlyRate;

    public AdminStaff(int staffId, String name,
                      double baseSalary,
                      int overtimeHours,
                      double hourlyRate) {

        super(staffId, name);

        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {

        double overtimePay = overtimeHours * hourlyRate;
        double gross = baseSalary + overtimePay;
        double tax = gross * 0.05;

        return gross - tax;
    }

    @Override
    public void displayDetails() {

        System.out.println("----- Admin Staff -----");
        System.out.println("ID: " + getStaffId());
        System.out.println("Name: " + getName());
        System.out.println("Salary: " + calculateSalary());
        System.out.println();
    }
}