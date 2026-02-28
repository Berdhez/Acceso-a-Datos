package com.cars.config;

import com.cars.model.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class DataSeeder {

        public static void seed() {
                Session session = HibernateUtil.getSessionFactory().openSession();
                Transaction tx = session.beginTransaction();
                try {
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

                        session.persist(new Policy("polA", carA));
                        session.persist(new Policy("polB", carB));

                        Accident accA = new Accident("accA", "Madrid");
                        Accident accB = new Accident("accB", "Teruel");
                        Accident accC = new Accident("accC", "Lugo");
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
}
