package com.bms.service;

import java.util.Scanner;
import com.bms.dao.BankDao;

public class BankServices {

    
    public static void bankMenu() {
    	BankDao dao = new BankDao();


        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n------ BANK MENU ------");
            System.out.println("1. Create Bank");
            System.out.println("2. View Banks");
            System.out.println("3. Update Bank");
            System.out.println("4. Delete Bank");
            System.out.println("5. Exit");

            System.out.print("Enter Option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.createBank();
                    break;

                case 2:
                    dao.viewBank();
                    break;

                case 3:
                    dao.updateBank();
                    break;

                case 4:
                    dao.deleteBank();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Option ❌");
            }
        }
    }
}