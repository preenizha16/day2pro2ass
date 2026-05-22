package com.day2pro2ass.models;



public class Principal extends Teacher {

    private double allowance;

    public Principal(int staffId, String name, String subject,
                     double baseSalary, double incentive,
                     double allowance) {

        super(staffId, name, subject, baseSalary, incentive);
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {

        double teacherSalary = super.calculateSalary();
        return teacherSalary + allowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("----- Principal -----");
        System.out.println("ID: " + getStaffId());
        System.out.println("Name: " + getName());
        System.out.println("Final Salary: " + calculateSalary());
        System.out.println();
    }
}