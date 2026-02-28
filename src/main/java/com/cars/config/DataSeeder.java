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
            Person personA = findOrCreate(session, Person.class, "personA",
                    new Person("personA", "Sergio Alejo", "c/Pez 1ºA"));
            Person personB = findOrCreate(session, Person.class, "personB",
                    new Person("personB", "Elia Bastian", "c/Pez 1ºB"));
            Person personC = findOrCreate(session, Person.class, "personC",
                    new Person("personC", "Juan Clade", "c/Pez 1ºC"));

            Car carA = findOrCreate(session, Car.class, "carA",
                    new Car("carA", "Ford Focus", 2011, personA));
            Car carB = findOrCreate(session, Car.class, "carB",
                    new Car("carB", "Seat Ibiza", 2012, personA));
            Car carC = findOrCreate(session, Car.class, "carC",
                    new Car("carC", "Renault Laguna", 2013, personB));
            Car carD = findOrCreate(session, Car.class, "carD",
                    new Car("carD", "Fiat Tipo", 2014, personC));

            findOrCreate(session, Policy.class, "polA", new Policy("polA", carA));
            findOrCreate(session, Policy.class, "polB", new Policy("polB", carB));

            Accident accA = findOrCreate(session, Accident.class, "accA",
                    new Accident("accA", "Madrid"));
            Accident accB = findOrCreate(session, Accident.class, "accB",
                    new Accident("accB", "Teruel"));
            Accident accC = findOrCreate(session, Accident.class, "accC",
                    new Accident("accC", "Lugo"));

            addAccidentIfMissing(carA, accA);
            addAccidentIfMissing(carA, accC);
            addAccidentIfMissing(carB, accA);
            addAccidentIfMissing(carC, accB);
            addAccidentIfMissing(carD, accB);
            addAccidentIfMissing(carD, accC);

            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    private static <T> T findOrCreate(Session session, Class<T> type, String id, T newEntity) {
        T existing = session.get(type, id);
        if (existing != null) {
            return existing;
        }
        session.persist(newEntity);
        return newEntity;
    }

    private static void addAccidentIfMissing(Car car, Accident accident) {
        if (!car.getAccidents().contains(accident)) {
            car.getAccidents().add(accident);
        }
    }
}
