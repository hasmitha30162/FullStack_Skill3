package com.inventory.HqlInventory;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.HqlInventory.dao.ProductDAO;
import com.inventory.HqlInventory.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();

        Session session = factory.openSession();

        ProductDAO dao = new ProductDAO();

        // Insert sample data (run once)
        dao.insertProducts(session);

        // HQL Query
        dao.sortByPriceAsc(session);

        dao.countProducts(session);

        session.close();
        factory.close();
    }
}
