package com.bms.dao;

import java.util.List;
import java.util.Scanner;

import com.bms.entity.Accounts;
import com.bms.entity.Branch;
import com.bms.entity.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class AccountDao {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("yash");

    public void createAccount() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        et.begin();

        System.out.print("Number of Accounts: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= count; i++) {

            System.out.println("\nEnter details for Account " + i);

            System.out.print("Account Number: ");
            String accountno = sc.nextLine();

            System.out.print("Account Balance: ");
            double balance = sc.nextDouble();
            sc.nextLine();

            // FIX: Now linking Branch and Customer to the Account
            System.out.print("Enter Branch ID: ");
            int branchId = sc.nextInt();

            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();
            sc.nextLine();

            Branch branch = em.find(Branch.class, branchId);
            Customer customer = em.find(Customer.class, customerId);

            Accounts account = new Accounts();
            account.setAccountNumber(accountno);
            account.setBalance(balance);
            account.setBranch(branch);     // FIX: was missing
            account.setCustomer(customer); // FIX: was missing

            em.persist(account);
        }

        et.commit();
        em.close();

        System.out.println("Account(s) created successfully.");
    }

    public void viewAccount() {

        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("select a FROM Accounts a");
        List<Accounts> list = query.getResultList();

        for (Accounts a : list) {
            System.out.println("-----------------");
            System.out.println("ID         : " + a.getId());
            System.out.println("Account No : " + a.getAccountNumber());
            System.out.println("Balance    : " + a.getBalance());
            System.out.println("Branch     : " + (a.getBranch() != null ? a.getBranch().getName() : "N/A"));
            System.out.println("Customer   : " + (a.getCustomer() != null ? a.getCustomer().getName() : "N/A"));
        }

        em.close();
    }

    public void updateAccount() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Accounts a = em.find(Accounts.class, id);

        if (a != null) {

            et.begin();

            System.out.print("New Account Number: ");
            String accountno = sc.nextLine();

            System.out.print("New Balance: ");
            double balance = sc.nextDouble();

            a.setAccountNumber(accountno);
            a.setBalance(balance);

            et.commit();
            System.out.println("Account updated successfully.");

        } else {
            System.out.println("Account not found.");
        }

        em.close();
    }

    public void deleteAccount() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();

        Accounts a = em.find(Accounts.class, id);

        if (a != null) {

            et.begin();
            em.remove(a);
            et.commit();
            System.out.println("Account deleted successfully.");

        } else {
            System.out.println("Account not found.");
        }

        em.close();
    }
}
