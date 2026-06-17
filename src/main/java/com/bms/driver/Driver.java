package com.bms.driver;

import java.util.Scanner;

import com.bms.service.AccountServices;
import com.bms.service.BankServices;
import com.bms.service.BranchServices;
import com.bms.service.CustomerServices;
import com.bms.service.LoanServices;

public class Driver {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // FIX: Wrap main menu in a loop so user can return after each action
        while (true) {
            System.out.println("\n-----BankManagementSystem-----");
            System.out.println("OPTION 1: MANAGE BANK");
            System.out.println("OPTION 2: MANAGE BRANCH");
            System.out.println("OPTION 3: MANAGE CUSTOMER");
            System.out.println("OPTION 4: MANAGE ACCOUNTS");
            System.out.println("OPTION 5: MANAGE LOAN");
            System.out.println("OPTION 6: EXIT");
            System.out.print("ENTER OPTION NO: ");

            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.println("MANAGE BANK");
                    BankServices.bankMenu();
                    break;

                case 2:
                    System.out.println("MANAGE BRANCH");
                    BranchServices.branchMenu();
                    break;

                case 3:
                    System.out.println("MANAGE CUSTOMER");
                    CustomerServices.customerMenu();
                    break;

                case 4:
                    System.out.println("MANAGE ACCOUNTS");
                    AccountServices.accountMenu();
                    break;

                case 5:
                    System.out.println("MANAGE LOAN");
                    LoanServices.loanMenu();
                    break;

                case 6:
                    System.out.println("EXITING... BYE!");
                    sc.close();
                    return;

                default:
                    System.err.println("Invalid choice. Please try again.");
            }
        }
    }
}
