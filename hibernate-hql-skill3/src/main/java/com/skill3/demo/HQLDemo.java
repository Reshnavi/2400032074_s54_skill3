package com.skill3.demo;

import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {
            // -------------------------------------------------------
            // NOTE: Run ProductDataLoader.main() ONCE before this
            // -------------------------------------------------------

            // Task 3a: Sort by price ascending
            sortProductsByPriceAscending(session);

            // Task 3b: Sort by price descending
            sortProductsByPriceDescending(session);

            // Task 4: Sort by quantity (highest first)
            sortProductsByQuantityDescending(session);

            // Task 5a: First 3 products
            getFirstThreeProducts(session);

            // Task 5b: Next 3 products
            getNextThreeProducts(session);

            // Task 5c: Generic pagination demo (page 2, size 3)
            getPaginatedProducts(session, 2, 3);

            // Task 6a: Count total products
            countTotalProducts(session);

            // Task 6b: Count products in stock
            countProductsInStock(session);

            // Task 6c: Count products grouped by description/category
            countProductsByDescription(session);

            // Task 6d: Min and max price
            findMinMaxPrice(session);

            // Task 7: Group by description (display style)
            groupProductsByDescription(session);

            // Task 7 (alt): Group with aggregation stats
            groupProductsWithAggregation(session);

            // Task 8: Filter by price range $20 - $100
            filterProductsByPriceRange(session, 20.0, 100.0);

            // Task 9a: Names starting with 'D'
            findProductsStartingWith(session, "D");

            // Task 9a: Names starting with 'M'
            findProductsStartingWith(session, "M");

            // Task 9b: Names ending with 'p'
            findProductsEndingWith(session, "p");

            // Task 9b: Names ending with 'set'
            findProductsEndingWith(session, "Set");

            // Task 9c: Names containing 'Desk'
            findProductsContaining(session, "Desk");

            // Task 9c: Names containing 'oo'
            findProductsContaining(session, "oo");

            // Task 9d: Names with exact length of 5
            findProductsByNameLength(session, 5);

            // Task 9d: Names with exact length of 7
            findProductsByNameLength(session, 7);

        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }

    // ===================================================================
    // TASK 3a: Sort by price ASCENDING
    // ===================================================================
    public static void sortProductsByPriceAscending(Session session) {
        String hql = "FROM Product p ORDER BY p.price ASC";
        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        System.out.println("\n=== Products Sorted by Price (Ascending) ===");
        for (Product p : products) {
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }

    // ===================================================================
    // TASK 3b: Sort by price DESCENDING
    // ===================================================================
    public static void sortProductsByPriceDescending(Session session) {
        String hql = "FROM Product p ORDER BY p.price DESC";
        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        System.out.println("\n=== Products Sorted by Price (Descending) ===");
        for (Product p : products) {
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }

    // ===================================================================
    // TASK 4: Sort by quantity (highest first)
    // ===================================================================
    public static void sortProductsByQuantityDescending(Session session) {
        String hql = "FROM Product p ORDER BY p.quantity DESC";
        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        System.out.println("\n=== Products Sorted by Quantity (Highest First) ===");
        for (Product p : products) {
            System.out.println(p.getName() + " - Quantity: " + p.getQuantity());
        }
    }

    // ===================================================================
    // TASK 5a: First 3 products (Page 1)
    // ===================================================================
    public static void getFirstThreeProducts(Session session) {
        String hql = "FROM Product p";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);
        List<Product> products = query.list();

        System.out.println("\n=== First 3 Products ===");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    // ===================================================================
    // TASK 5b: Next 3 products (Page 2)
    // ===================================================================
    public static void getNextThreeProducts(Session session) {
        String hql = "FROM Product p";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);
        List<Product> products = query.list();

        System.out.println("\n=== Next 3 Products ===");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    // ===================================================================
    // TASK 5 (Generic): Pagination by page number and size
    // ===================================================================
    public static void getPaginatedProducts(Session session, int pageNumber, int pageSize) {
        String hql = "FROM Product p";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setFirstResult((pageNumber - 1) * pageSize);
        query.setMaxResults(pageSize);
        List<Product> products = query.list();

        System.out.println("\n=== Page " + pageNumber + " (Size: " + pageSize + ") ===");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    // ===================================================================
    // TASK 6a: COUNT total products
    // ===================================================================
    public static void countTotalProducts(Session session) {
        String hql = "SELECT COUNT(p) FROM Product p";
        Query<Long> query = session.createQuery(hql, Long.class);
        Long count = query.uniqueResult();

        System.out.println("\n=== Total Number of Products ===");
        System.out.println("Total Products: " + count);
    }

    // ===================================================================
    // TASK 6b: COUNT products where quantity > 0
    // ===================================================================
    public static void countProductsInStock(Session session) {
        String hql = "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0";
        Query<Long> query = session.createQuery(hql, Long.class);
        Long count = query.uniqueResult();

        System.out.println("\n=== Products in Stock (Quantity > 0) ===");
        System.out.println("Products in Stock: " + count);
    }

    // ===================================================================
    // TASK 6c: COUNT products grouped by description/category
    // ===================================================================
    public static void countProductsByDescription(Session session) {
        String hql = "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        List<Object[]> results = query.list();

        System.out.println("\n=== Products Grouped by Description ===");
        for (Object[] result : results) {
            String description = (String) result[0];
            Long count = (Long) result[1];
            System.out.println(description + ": " + count + " products");
        }
    }

    // ===================================================================
    // TASK 6d: MIN and MAX price
    // ===================================================================
    public static void findMinMaxPrice(Session session) {
        String hql = "SELECT MIN(p.price), MAX(p.price) FROM Product p";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        Object[] result = query.uniqueResult();

        Double minPrice = (Double) result[0];
        Double maxPrice = (Double) result[1];

        System.out.println("\n=== Price Range ===");
        System.out.println("Minimum Price: $" + minPrice);
        System.out.println("Maximum Price: $" + maxPrice);
    }

    // ===================================================================
    // TASK 7: GROUP BY description (display grouped list)
    // ===================================================================
    public static void groupProductsByDescription(Session session) {
        String hql = "SELECT p.description, p.name, p.price FROM Product p ORDER BY p.description";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        List<Object[]> results = query.list();

        System.out.println("\n=== Products Grouped by Description ===");
        String currentDescription = "";
        for (Object[] result : results) {
            String description = (String) result[0];
            String name        = (String) result[1];
            Double price       = (Double) result[2];

            if (!description.equals(currentDescription)) {
                System.out.println("\n" + description + ":");
                currentDescription = description;
            }
            System.out.println("  - " + name + " ($" + price + ")");
        }
    }

    // ===================================================================
    // TASK 7 (Alt): GROUP BY with COUNT, AVG, SUM aggregation
    // ===================================================================
    public static void groupProductsWithAggregation(Session session) {
        String hql = "SELECT p.description, COUNT(p), AVG(p.price), SUM(p.quantity) " +
                     "FROM Product p GROUP BY p.description";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        List<Object[]> results = query.list();

        System.out.println("\n=== Product Statistics by Category ===");
        for (Object[] result : results) {
            String description  = (String) result[0];
            Long   count        = (Long)   result[1];
            Double avgPrice     = (Double) result[2];
            Long   totalQty     = (Long)   result[3];

            System.out.println(description + ":");
            System.out.println("  Count:          " + count);
            System.out.println("  Avg Price:      $" + String.format("%.2f", avgPrice));
            System.out.println("  Total Quantity: " + totalQty);
        }
    }

    // ===================================================================
    // TASK 8: Filter products by price range (BETWEEN)
    // ===================================================================
    public static void filterProductsByPriceRange(Session session, double minPrice, double maxPrice) {
        String hql = "FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("minPrice", minPrice);
        query.setParameter("maxPrice", maxPrice);
        List<Product> products = query.list();

        System.out.println("\n=== Products Between $" + minPrice + " and $" + maxPrice + " ===");
        for (Product p : products) {
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }

    // ===================================================================
    // TASK 9a: LIKE - names STARTING WITH prefix
    // ===================================================================
    public static void findProductsStartingWith(Session session, String prefix) {
        String hql = "FROM Product p WHERE p.name LIKE :pattern";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("pattern", prefix + "%");
        List<Product> products = query.list();

        System.out.println("\n=== Products Starting with '" + prefix + "' ===");
        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

    // ===================================================================
    // TASK 9b: LIKE - names ENDING WITH suffix
    // ===================================================================
    public static void findProductsEndingWith(Session session, String suffix) {
        String hql = "FROM Product p WHERE p.name LIKE :pattern";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("pattern", "%" + suffix);
        List<Product> products = query.list();

        System.out.println("\n=== Products Ending with '" + suffix + "' ===");
        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

    // ===================================================================
    // TASK 9c: LIKE - names CONTAINING substring anywhere
    // ===================================================================
    public static void findProductsContaining(Session session, String substring) {
        String hql = "FROM Product p WHERE p.name LIKE :pattern";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("pattern", "%" + substring + "%");
        List<Product> products = query.list();

        System.out.println("\n=== Products Containing '" + substring + "' ===");
        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

    // ===================================================================
    // TASK 9d: Filter by EXACT name length using LENGTH()
    // ===================================================================
    public static void findProductsByNameLength(Session session, int length) {
        String hql = "FROM Product p WHERE LENGTH(p.name) = :length";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("length", length);
        List<Product> products = query.list();

        System.out.println("\n=== Products with Name Length " + length + " ===");
        for (Product p : products) {
            System.out.println(p.getName() + " (Length: " + p.getName().length() + ")");
        }
    }
}