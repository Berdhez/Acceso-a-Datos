package com.cars.config;

import com.cars.model.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.time.LocalDate;
import java.util.List;

public class DataSeeder {

    public static void seed() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            if (isDatabasePopulated(session)) {
                tx.commit();
                return;
            }

            Person personA = new Person("personA", "Sergio Alejo", "c/Pez 1ºA");
            Person personB = new Person("personB", "Elia Bastian", "c/Pez 1ºB");
            Person personC = new Person("personC", "Juan Clade", "c/Pez 1ºC");
            session.persist(personA);
            session.persist(personB);
            session.persist(personC);

            Car carA = new Car("carA", "Ford Focus", 2011, personA);
            Car carB = new Car("carB", "Seat Ibiza", 2012, personA);
            Car carC = new Car("carC", "Renault Laguna", 2013, personB);
            Car carD = new Car("carD", "Fiat Tipo", 2014, personC);
            session.persist(carA);
            session.persist(carB);
            session.persist(carC);
            session.persist(carD);

            Policy polA = new Policy("polA", carA);
            Policy polB = new Policy("polB", carB);
            session.persist(polA);
            session.persist(polB);

            Accident accA = new Accident("accA", "Madrid", LocalDate.of(2020, 1, 1));
            Accident accB = new Accident("accB", "Teruel", LocalDate.of(2021, 6, 15));
            Accident accC = new Accident("accC", "Lugo", LocalDate.of(2022, 3, 10));
            session.persist(accA);
            session.persist(accB);
            session.persist(accC);

            carA.getAccidents().addAll(List.of(accA, accC));
            carB.getAccidents().add(accA);
            carC.getAccidents().add(accB);
            carD.getAccidents().addAll(List.of(accB, accC));

            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    private static boolean isDatabasePopulated(Session session) {
        Long count = session.createQuery("SELECT COUNT(p) FROM Person p", Long.class).uniqueResult();
        return count != null && count > 0;
    }
}
