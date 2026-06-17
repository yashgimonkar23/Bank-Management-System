package com.bms.service;

import java.util.Scanner;

import com.bms.dao.AccountDao;

public class AccountServices {

    // FIX: Added while loop + renamed to camelCase for consistency
    public static void accountMenu() {
        AccountDao accountdao = new AccountDao();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nWELCOME TO ACCOUNT SERVICES");
            System.out.println("OPTION 1: Create New Account");
            System.out.println("OPTION 2: View All Accounts");
            System.out.println("OPTION 3: Update An Account");
            System.out.println("OPTION 4: Delete An Account");
            System.out.println("OPTION 5: Back To Main Menu");
            System.out.print("ENTER OPTION NO: ");

            int option = sc.nextInt();

            switch (option) {
                case 1: accountdao.createAccount(); break;
                case 2: accountdao.viewAccount();   break;
                case 3: accountdao.updateAccount(); break;
                case 4: accountdao.deleteAccount(); break;
                case 5: return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
