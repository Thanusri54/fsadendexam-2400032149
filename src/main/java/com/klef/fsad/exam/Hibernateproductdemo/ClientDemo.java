package com.klef.fsad.exam.Hibernateproductdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT OPERATION

        Product p = new Product();

        p.setName("Laptop");
        p.setDescription("Dell Product");
        p.setStatus("Available");

        session.save(p);

        System.out.println("Inserted Successfully");



        // UPDATE OPERATION

        Product p1 = session.get(Product.class,1);

        p1.setName("Mobile");

        p1.setStatus("Out Of Stock");

        session.update(p1);

        System.out.println("Updated Successfully");



        tx.commit();

        session.close();
        sf.close();
    }
}