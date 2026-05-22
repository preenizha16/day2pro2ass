package com.day2pro2ass;

import com.day2pro2ass.models.AdminStaff;
import com.day2pro2ass.models.Intern;
import com.day2pro2ass.models.Principal;
import com.day2pro2ass.models.Teacher;
import com.day2pro2ass.services.StaffService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       StaffService service = new StaffService();

        Teacher teacher =
                new Teacher(101, "Arun",
                        "Maths", 50000, 5000);

        Principal principal =
                new Principal(102, "Meena",
                        "Science", 80000,
                        10000, 15000);

        AdminStaff admin =
                new AdminStaff(103, "Karthik",
                        30000, 10, 500);

        Intern intern =
                new Intern(104, "Riya", 12000);

        // Add Staff
        service.addStaff(teacher);
        service.addStaff(principal);
        service.addStaff(admin);
        service.addStaff(intern);

        // Display Staff
        service.displayAllStaff();

        // Total Salary
        System.out.println("================================");
        System.out.println("Total Salary Payout: "
                + service.calculateTotalPayout());
    }
    }

