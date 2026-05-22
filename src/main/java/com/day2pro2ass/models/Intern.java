package com.day2pro2ass.models;



public class Intern extends Staff {

    private double stipend;

    public Intern(int staffId, String name, double stipend) {

        super(staffId, name);
        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {

        // No tax for interns
        return stipend;
    }

    @Override
    public void displayDetails() {

        System.out.println("----- Intern -----");
        System.out.println("ID: " + getStaffId());
        System.out.println("Name: " + getName());
        System.out.println("Stipend: " + calculateSalary());
        System.out.println();
    }
}