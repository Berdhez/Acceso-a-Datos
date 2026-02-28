package com.cars.service;

import com.cars.config.HibernateUtil;
import com.cars.model.Car;
import com.cars.model.Policy;
import com.cars.repository.CarRepository;
import com.cars.repository.PolicyRepository;
import com.cars.repository.impl.CarRepositoryImpl;
import com.cars.repository.impl.PolicyRepositoryImpl;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.Optional;

public class PolicyService {

    private final PolicyRepository policyRepository = new PolicyRepositoryImpl();
    private final CarRepository carRepository = new CarRepositoryImpl();

    public void createPolicy(Policy policy) {
        executeInTransaction(session -> {
            if (policy.getCar().getPolicy() != null) {
                throw new IllegalStateException(
                        "El coche " + policy.getCar().getLicenseId() + " ya tiene una póliza asignada.");
            }
            policyRepository.save(policy);
        });
    }

    public Optional<Policy> findById(String policyId) {
        return executeInTransactionWithResult(session -> policyRepository.findById(policyId));
    }

    public List<Policy> findAll() {
        return executeInTransactionWithResult(session -> policyRepository.findAll());
    }

    public void deletePolicy(String policyId) {
        executeInTransaction(session -> {
            Optional<Policy> found = policyRepository.findById(policyId);
            if (found.isEmpty()) {
                throw new IllegalArgumentException("Póliza no encontrada: " + policyId);
            }
            policyRepository.delete(found.get());
        });
    }

    public Optional<Car> findCarById(String licenseId) {
        return executeInTransactionWithResult(session -> carRepository.findById(licenseId));
    }

    private void executeInTransaction(TransactionAction action) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            action.execute(session);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        }
    }

    private <T> T executeInTransactionWithResult(TransactionSupplier<T> supplier) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            T result = supplier.get(session);
            tx.commit();
            return result;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        }
    }

    @FunctionalInterface
    private interface TransactionAction {
        void execute(Session session);
    }

    @FunctionalInterface
    private interface TransactionSupplier<T> {
        T get(Session session);
    }
}
