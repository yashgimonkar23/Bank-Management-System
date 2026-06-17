package com.bms.dao;

import java.util.List;
import java.util.Scanner;

import com.bms.entity.Bank;

import jakarta.persistence.*;

public class BankDao {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("yash");

 
    public void createBank() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Head Office Address: ");
        String address = sc.nextLine();

        Bank bank = new Bank();
        bank.setName(name);
        bank.setAddress(address);

        et.begin();
        em.persist(bank);
        et.commit();

        em.close();

        System.out.println("Bank Created Successfully ");
    }


    public void viewBank() {

        EntityManager em = emf.createEntityManager();

        List<Bank> list =
                em.createQuery("SELECT b FROM Bank b", Bank.class)
                  .getResultList();

        for (Bank b : list) {
            System.out.println("------------------------");
            System.out.println("ID: " + b.getId());
            System.out.println("Name: " + b.getName());
            System.out.println("Address: " + b.getAddress());
        }

        em.close();
    }


    public void updateBank() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Bank bank = em.find(Bank.class, id);

        if (bank != null) {

            System.out.print("Enter New Name: ");
            bank.setName(sc.nextLine());

            System.out.print("Enter New Address: ");
            bank.setAddress(sc.nextLine());

            et.begin();
            et.commit();

            System.out.println("Bank Updated Successfully ");

        } else {
            System.out.println("Bank Not Found ");
        }

        em.close();
    }

  
    public void deleteBank() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank ID to Delete: ");
        int id = sc.nextInt();

        Bank bank = em.find(Bank.class, id);

        if (bank != null) {

            et.begin();
            em.remove(bank);
            et.commit();

            System.out.println("Bank Deleted Successfully ");

        } else {
            System.out.println("Bank Not Found ");
        }

        em.close();
    }
}