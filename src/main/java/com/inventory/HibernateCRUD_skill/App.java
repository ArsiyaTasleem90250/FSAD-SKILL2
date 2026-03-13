package com.inventory.HibernateCRUD_skill;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();

        // INSERT 4 Products
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            Product p1 = new Product("Laptop", "Gaming Laptop", 85000, 10);
            Product p2 = new Product("Keyboard", "Mechanical Keyboard", 2500, 20);
            Product p3 = new Product("Mouse", "Wireless Mouse", 1200, 30);
            Product p4 = new Product("Monitor", "LED Monitor 24 inch", 15000, 15);

            session.save(p1);
            session.save(p2);
            session.save(p3);
            session.save(p4);

            session.getTransaction().commit();
            System.out.println("4 Products Inserted");
        }

        // RETRIEVE Product with ID 1
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            Product product = session.get(Product.class, 1);
            if (product != null) {
                System.out.println("Retrieved Product Name: " + product.getName());
            }

            session.getTransaction().commit();
        }

        // UPDATE Product with ID 1
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            Product product = session.get(Product.class, 1);
            if (product != null) {
                product.setPrice(90000);
                session.update(product);
                System.out.println("Product Updated");
            }

            session.getTransaction().commit();
        }

        // DELETE Product with ID 2
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            Product deleteProduct = session.get(Product.class, 2);
            if (deleteProduct != null) {
                session.delete(deleteProduct);
                System.out.println("Product Deleted");
            }

            session.getTransaction().commit();
        }

        HibernateUtil.shutdown();
    }
}