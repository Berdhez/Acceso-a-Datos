package com.cars.repository.impl;

import com.cars.config.HibernateUtil;
import com.cars.model.Policy;
import com.cars.repository.PolicyRepository;
import org.hibernate.Session;
import java.util.List;
import java.util.Optional;

public class PolicyRepositoryImpl implements PolicyRepository {

    @Override
    public void save(Policy policy) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.persist(policy);
    }

    @Override
    public Optional<Policy> findById(String policyId) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return Optional.ofNullable(session.get(Policy.class, policyId));
    }

    @Override
    public List<Policy> findAll() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        return session.createQuery("FROM Policy", Policy.class).list();
    }

    @Override
    public void delete(Policy policy) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.remove(session.contains(policy) ? policy : session.merge(policy));
    }
}
