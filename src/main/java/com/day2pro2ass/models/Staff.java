package com.day2pro2ass.models;



public abstract class Staff {

    private int staffId;
    private String name;

    public Staff(int staffId, String name) {
        this.staffId = staffId;
        this.name = name;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    // Abstract methods
    public abstract double calculateSalary();

    public abstract void displayDetails();
}
