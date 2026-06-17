package com.bms.dao;

import java.util.List;
import java.util.Scanner;

import com.bms.entity.Branch;
import com.bms.entity.Customer;
import com.bms.entity.Loan;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class LoanDao {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("yash");


    public void createLoan() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        et.begin();

        System.out.print("Number of Loans : ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= count; i++) {

            System.out.println("\nEnter details for Loan " + i);

            System.out.print("Loan Type : ");
            String type = sc.nextLine();

            System.out.print("Loan Amount : ");
            double amount = sc.nextDouble();

            System.out.print("Enter Branch ID : ");
            int branchId = sc.nextInt();

            System.out.print("Enter Customer ID : ");
            int customerId = sc.nextInt();
            sc.nextLine();

            Branch branch = em.find(Branch.class, branchId);
            Customer customer = em.find(Customer.class, customerId);

            Loan loan = new Loan();
            loan.setLoanType(type);
            loan.setAmount(amount);
            loan.setBranch(branch);
            loan.setCustomer(customer);

            em.persist(loan);
        }

        et.commit();
        em.close();

        System.out.println("Loan inserted successfully ✅");
    }


    public void viewLoan() {

        EntityManager em = emf.createEntityManager();

        Query query = em.createQuery("select l FROM Loan l");
        List<Loan> list = query.getResultList();

        for (Loan l : list) {
            System.out.println("-----------------");
            System.out.println("ID : " + l.getId());
            System.out.println("Type : " + l.getLoanType());
            System.out.println("Amount : " + l.getAmount());
        }

        em.close();
    }

   
    public void updateLoan() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Loan ID : ");
        int id = sc.nextInt();

        Loan l = em.find(Loan.class, id);

        if (l != null) {

            et.begin();

            System.out.print("New Loan Amount : ");
            double amount = sc.nextDouble();

            l.setAmount(amount);

            et.commit();
            System.out.println("Loan updated successfully ✅");

        } else {
            System.out.println("Loan not found ❌");
        }

        em.close();
    }

    
    public void deleteLoan() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Loan ID : ");
        int id = sc.nextInt();

        Loan l = em.find(Loan.class, id);

        if (l != null) {

            et.begin();
            em.remove(l);
            et.commit();

            System.out.println("Loan deleted successfully ✅");

        } else {
            System.out.println("Loan not found ❌");
        }

        em.close();
    }
}