package com.day2pro2ass.services;



import java.util.ArrayList;

import com.day2pro2ass.models.Staff;

public class StaffService {

    private ArrayList<Staff> staffList = new ArrayList<>();

    // Add staff
    public void addStaff(Staff staff) {

        staffList.add(staff);
    }

    // Display all staff
    public void displayAllStaff() {

        for (Staff s : staffList) {

            s.displayDetails();
        }
    }

    // Calculate total salary payout
    public double calculateTotalPayout() {

        double total = 0;

        for (Staff s : staffList) {

            total += s.calculateSalary();
        }

        return total;
    }
}