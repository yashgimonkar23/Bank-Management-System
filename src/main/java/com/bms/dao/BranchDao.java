package com.bms.dao;

import java.util.List;
import java.util.Scanner;

import com.bms.entity.Branch;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class BranchDao {

    // FIX: Only keep the factory at class level; create EntityManager per method
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("yash");

    public void createBranch() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        et.begin();

        System.out.print("Number of branches: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= count; i++) {

            System.out.println("\nEnter details for Branch " + i);

            System.out.print("Branch Name: ");
            String name = sc.nextLine();

            System.out.print("Location: ");
            String location = sc.nextLine();

            Branch branch = new Branch();
            branch.setName(name);
            branch.setLocation(location);

            em.persist(branch);
        }

        et.commit();
        em.close();

        System.out.println("Branch(es) created successfully.");
    }

    public void viewBranch() {

        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("select b FROM Branch b");
        List<Branch> list = query.getResultList();

        for (Branch b : list) {
            System.out.println("-----------------");
            System.out.println("ID       : " + b.getId());
            System.out.println("Name     : " + b.getName());
            System.out.println("Location : " + b.getLocation());
        }

        em.close();
    }

    public void updateBranch() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Branch ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Branch b = em.find(Branch.class, id);

        if (b != null) {

            et.begin();

            System.out.print("New Branch Name: ");
            String name = sc.nextLine();

            System.out.print("New Location: ");
            String location = sc.nextLine(); // FIX: was sc.next() which broke multi-word locations

            b.setName(name);
            b.setLocation(location);

            em.merge(b);
            et.commit();

            System.out.println("Branch updated successfully.");

        } else {
            System.out.println("Branch not found.");
        }

        em.close();
    }

    public void deleteBranch() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Branch ID to delete: ");
        int id = sc.nextInt();

        Branch branch = em.find(Branch.class, id);

        if (branch != null) {

            et.begin();
            em.remove(branch);
            et.commit();
            System.out.println("Branch deleted successfully.");

        } else {
            System.out.println("Branch not found.");
        }

        em.close();
    }
}
