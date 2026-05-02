package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    private static SessionFactory sessionFactory;

    // Initialize SessionFactory
    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("SessionFactory creation failed: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    // Insert a new CustomerAccount record
    public static void insertCustomerAccount(CustomerAccount account) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(account);
            tx.commit();
            System.out.println("Record inserted successfully: " + account);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Insert failed: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    // Update Name based on ID
    public static void updateName(int id, String newName) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            CustomerAccount account = session.get(CustomerAccount.class, id);
            if (account != null) {
                account.setName(newName);
                session.update(account);
                tx.commit();
                System.out.println("Name updated successfully for ID " + id + ": " + account);
            } else {
                System.out.println("No record found with ID: " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Update name failed: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    // Update Status based on ID
    public static void updateStatus(int id, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            CustomerAccount account = session.get(CustomerAccount.class, id);
            if (account != null) {
                account.setStatus(newStatus);
                session.update(account);
                tx.commit();
                System.out.println("Status updated successfully for ID " + id + ": " + account);
            } else {
                System.out.println("No record found with ID: " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Update status failed: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    public static void main(String[] args) {
        // --- INSERT a new record ---
        CustomerAccount newAccount = new CustomerAccount(
                "John Doe",
                "Premium customer account",
                new Date(),
                "Active",
                "john.doe@example.com",
                "9876543210"
        );
        insertCustomerAccount(newAccount);

        // --- UPDATE Name by ID ---
        updateName(1, "Jane Doe");

        // --- UPDATE Status by ID ---
        updateStatus(1, "Inactive");

        // Close SessionFactory
        sessionFactory.close();
    }
}
