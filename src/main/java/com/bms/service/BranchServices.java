package com.bms.service;

import java.util.Scanner;

import com.bms.dao.BranchDao;

public class BranchServices {

    // FIX: Added while loop + renamed to camelCase for consistency
    public static void branchMenu() {
        BranchDao branchdao = new BranchDao();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nWELCOME TO BRANCH SERVICES");
            System.out.println("OPTION 1: Create New Branch");
            System.out.println("OPTION 2: View All Branches");
            System.out.println("OPTION 3: Update A Branch");
            System.out.println("OPTION 4: Delete A Branch");
            System.out.println("OPTION 5: Back To Main Menu");
            System.out.print("ENTER OPTION NO: ");

            int option = sc.nextInt();

            switch (option) {
                case 1: branchdao.createBranch(); break;
                case 2: branchdao.viewBranch();   break;
                case 3: branchdao.updateBranch(); break;
                case 4: branchdao.deleteBranch(); break;
                case 5: return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
