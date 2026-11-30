package com.mycompany.sql;

import org.hibernate.Session;
import util.HibernateUtil;

public class TestConnection {

    public static void main(String[] args) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        System.out.println("Connected Successfully");

        session.close();
    }
}
