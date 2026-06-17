package com.bms.service;

import java.util.Scanner;

import com.bms.dao.LoanDao;

public class LoanServices {

    // FIX: Added while loop so menu stays open after each action
    public static void loanMenu() {
        LoanDao loandao = new LoanDao();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nWELCOME TO LOAN SERVICES");
            System.out.println("OPTION 1: Create New Loan");
            System.out.println("OPTION 2: View All Loans");
            System.out.println("OPTION 3: Update A Loan");
            System.out.println("OPTION 4: Delete A Loan");
            System.out.println("OPTION 5: Back To Main Menu");
            System.out.print("ENTER OPTION NO: ");

            int option = sc.nextInt();

            switch (option) {
                case 1: loandao.createLoan();  break;
                case 2: loandao.viewLoan();    break;
                case 3: loandao.updateLoan();  break;
                case 4: loandao.deleteLoan();  break;
                case 5: return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
