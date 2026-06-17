package com.bms.service;

import java.util.Scanner;

import com.bms.dao.CustomerDao;

public class CustomerServices {

    // FIX: Made static and renamed to match consistent naming style
    public static void customerMenu() {
        CustomerDao customer = new CustomerDao();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nWELCOME TO CUSTOMER SERVICES");
            System.out.println("OPTION 1: Create New Customer");
            System.out.println("OPTION 2: View All Customers");
            System.out.println("OPTION 3: Update A Customer");
            System.out.println("OPTION 4: Delete A Customer");
            System.out.println("OPTION 5: Back To Main Menu");
            System.out.print("ENTER OPTION NO: ");

            int option = sc.nextInt();

            switch (option) {
                case 1: customer.insertCustomer(); break;
                case 2: customer.view_customer();  break;
                case 3: customer.updateCustomer(); break;
                case 4: customer.deleteCustomer(); break;
                case 5: return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
