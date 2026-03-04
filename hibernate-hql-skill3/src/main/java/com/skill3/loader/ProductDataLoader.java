package com.skill3.loader;

import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class ProductDataLoader {

    public static void loadSampleProducts(Session session) {
        Transaction transaction = session.beginTransaction();

        // Task 2: 8 sample products
        session.save(new Product("Laptop",     899.99, 15,  "Electronics"));
        session.save(new Product("Mouse",       25.50, 50,  "Electronics"));
        session.save(new Product("Keyboard",    45.00, 30,  "Electronics"));
        session.save(new Product("Monitor",    299.99, 20,  "Electronics"));
        session.save(new Product("Desk Chair", 150.00, 0,   "Furniture"));
        session.save(new Product("Desk Lamp",   35.75, 25,  "Furniture"));
        session.save(new Product("Notebook",     5.99, 100, "Stationery"));
        session.save(new Product("Pen Set",     12.50, 75,  "Stationery"));

        transaction.commit();
        System.out.println("✅ Sample products loaded successfully!");
    }

    // Run this ONCE to populate the database
    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        loadSampleProducts(session);

        session.close();
        HibernateUtil.shutdown();
    }
}