package com.cars.service;

import com.cars.config.HibernateUtil;
import com.cars.model.Accident;
import com.cars.model.Car;
import com.cars.repository.AccidentRepository;
import com.cars.repository.CarRepository;
import com.cars.repository.impl.AccidentRepositoryImpl;
import com.cars.repository.impl.CarRepositoryImpl;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.Optional;

public class AccidentService {

    private final AccidentRepository accidentRepository = new AccidentRepositoryImpl();
    private final CarRepository carRepository = new CarRepositoryImpl();

    public void createAccident(Accident accident) {
        executeInTransaction(session -> accidentRepository.save(accident));
    }

    public boolean createAccidentForCar(Accident accident, String carId) {
        return executeInTransactionWithResult(session -> {
            accidentRepository.save(accident);
            Optional<Car> car = carRepository.findById(carId);
            if (car.isPresent()) {
                car.get().getAccidents().add(accident);
                return true;
            }
            return false;
        });
    }

    public Optional<Accident> findById(String reportNumber) {
        return executeInTransactionWithResult(session -> accidentRepository.findById(reportNumber));
    }

    public List<Accident> findAll() {
        return executeInTransactionWithResult(session -> accidentRepository.findAll());
    }

    public void deleteAccident(String reportNumber) {
        executeInTransaction(session -> {
            Optional<Accident> found = accidentRepository.findById(reportNumber);
            if (found.isEmpty()) {
                throw new IllegalArgumentException("Accidente no encontrado: " + reportNumber);
            }
            Accident accident = found.get();
            accident.getCars().forEach(car -> car.getAccidents().remove(accident));
            accidentRepository.delete(accident);
        });
    }

    public List<Accident> findByLocation(String location) {
        return executeInTransactionWithResult(session -> accidentRepository.findByLocation(location));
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
