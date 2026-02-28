package com.cars.repository.impl;

import com.cars.config.HibernateUtil;
import com.cars.model.Person;
import com.cars.repository.PersonRepository;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Optional;

public class PersonRepositoryImpl implements PersonRepository {

    @Override
    public void save(Person person) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.persist(person);
    }

    @Override
    public Optional<Person> findById(String driverId) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return Optional.ofNullable(session.get(Person.class, driverId));
    }

    @Override
    public List<Person> findAll() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return session.createQuery("FROM Person", Person.class).list();
    }

    @Override
    public void delete(Person person) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.remove(session.contains(person) ? person : session.merge(person));
    }

    @Override
    public Optional<Person> findPersonWithMostCars() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Query<Person> query = session.createQuery(
                "SELECT c.owner FROM Car c GROUP BY c.owner ORDER BY COUNT(c) DESC",
                Person.class);
        query.setMaxResults(1);
        return query.uniqueResultOptional();
    }

    @Override
    public List<Person> findAllWithCarsAndPolicies() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return session.createQuery(
                "SELECT DISTINCT p FROM Person p LEFT JOIN FETCH p.cars c LEFT JOIN FETCH c.policy",
                Person.class).list();
    }
}
