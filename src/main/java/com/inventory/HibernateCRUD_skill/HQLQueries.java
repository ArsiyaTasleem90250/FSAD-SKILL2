package com.inventory.HibernateCRUD_skill;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

public class HQLQueries {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        session.beginTransaction();

        // SORT BY PRICE ASC
        Query<Product> q1 = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);

        List<Product> list = q1.list();

        for(Product p : list)
            System.out.println(p.getName()+" "+p.getPrice());

        session.getTransaction().commit();
        session.close();
        HibernateUtil.shutdown();
    }
}