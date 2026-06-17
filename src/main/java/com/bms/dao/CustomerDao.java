package com.bms.dao;

import java.util.List;
import java.util.Scanner;

import com.bms.entity.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class CustomerDao {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("yash");

    public void insertCustomer() {

        // FIX: Create fresh EntityManager per method (not at class level)
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        et.begin();

        System.out.print("Number of customers: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= count; i++) {

            System.out.println("\nEnter details for Customer " + i);

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Phone: ");
            String phone = sc.nextLine();
            // FIX: Removed the extra sc.nextLine() that was skipping input

            Customer customer = new Customer();
            customer.setName(name);
            customer.setEmail(email);
            customer.setPhone(phone);

            em.persist(customer);
        }

        et.commit();
        em.close();

        System.out.println("Customer(s) inserted successfully.");
    }

    public void view_customer() {

        EntityManager em = emf.createEntityManager();
        Query q = em.createQuery("select c from Customer c");
        List<Customer> l = q.getResultList();

        for (Customer c1 : l) {
            System.out.println("-----------------");
            System.out.println("ID    : " + c1.getId());
            System.out.println("Name  : " + c1.getName());
            System.out.println("Email : " + c1.getEmail());
            System.out.println("Phone : " + c1.getPhone());
        }

        em.close();
    }

    public void updateCustomer() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Customer customer = em.find(Customer.class, id);

        if (customer != null) {

            et.begin();

            System.out.print("Enter new Name: ");
            String name = sc.nextLine();

            System.out.print("Enter new Email: ");
            String email = sc.nextLine();

            System.out.print("Enter new Phone: ");
            String phone = sc.nextLine();

            customer.setName(name);
            customer.setEmail(email);
            customer.setPhone(phone);

            et.commit();
            System.out.println("Customer updated successfully.");

        } else {
            System.out.println("Customer not found.");
        }

        em.close();
    }

    public void deleteCustomer() {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer ID to delete: ");
        int id = sc.nextInt();

        Customer customer = em.find(Customer.class, id);

        if (customer != null) {

            et.begin();
            em.remove(customer);
            et.commit();
            System.out.println("Customer deleted successfully.");

        } else {
            System.out.println("Customer not found.");
        }

        em.close();
    }
}
