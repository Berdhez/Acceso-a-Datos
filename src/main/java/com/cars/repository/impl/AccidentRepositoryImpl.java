package com.cars.repository.impl;

import com.cars.config.HibernateUtil;
import com.cars.model.Accident;
import com.cars.repository.AccidentRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import java.util.List;
import java.util.Optional;

public class AccidentRepositoryImpl implements AccidentRepository {

    @Override
    public void save(Accident accident) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.persist(accident);
    }

    @Override
    public Optional<Accident> findById(String reportNumber) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return Optional.ofNullable(session.get(Accident.class, reportNumber));
    }

    @Override
    public List<Accident> findAll() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return session.createQuery("FROM Accident", Accident.class).list();
    }

    @Override
    public void delete(Accident accident) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.remove(session.contains(accident) ? accident : session.merge(accident));
    }

    @Override
    public List<Accident> findByLocation(String location) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Accident> cq = cb.createQuery(Accident.class);
        Root<Accident> root = cq.from(Accident.class);

        cq.select(root).where(cb.equal(root.get("location"), location));

        return session.createQuery(cq).list();
    }
}
