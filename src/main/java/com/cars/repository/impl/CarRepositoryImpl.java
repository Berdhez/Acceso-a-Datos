package com.cars.repository.impl;

import com.cars.config.HibernateUtil;
import com.cars.model.Car;
import com.cars.repository.CarRepository;
import jakarta.persistence.criteria.*;
import org.hibernate.Session;
import java.util.List;
import java.util.Optional;

public class CarRepositoryImpl implements CarRepository {

    @Override
    public void save(Car car) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.persist(car);
    }

    @Override
    public Optional<Car> findById(String licenseId) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return Optional.ofNullable(session.get(Car.class, licenseId));
    }

    @Override
    public List<Car> findAll() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return session.createQuery("FROM Car", Car.class).list();
    }

    @Override
    public void delete(Car car) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.remove(session.contains(car) ? car : session.merge(car));
    }

    @Override
    public List<Car> findCarsWithoutPolicy() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return session.createQuery(
                "FROM Car c WHERE c.policy IS NULL", Car.class).list();
    }

    @Override
    public List<Car> findCarsByAccidentLocation(String location) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Car> cq = cb.createQuery(Car.class);
        Root<Car> carRoot = cq.from(Car.class);
        Join<Object, Object> accidents = carRoot.join("accidents");

        cq.select(carRoot)
                .distinct(true)
                .where(cb.equal(accidents.get("location"), location));

        return session.createQuery(cq).list();
    }

    @Override
    public List<Car> findCarsByYear(int year) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Car> cq = cb.createQuery(Car.class);
        Root<Car> carRoot = cq.from(Car.class);
        Join<Object, Object> accidents = carRoot.join("accidents", JoinType.LEFT);

        cq.select(carRoot)
                .distinct(true)
                .where(cb.equal(carRoot.get("year"), year))
                .orderBy(cb.asc(accidents.get("location")));

        return session.createQuery(cq).list();
    }
}
