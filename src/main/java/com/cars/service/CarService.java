package com.cars.service;

import com.cars.config.HibernateUtil;
import com.cars.model.Car;
import com.cars.model.Person;
import com.cars.repository.CarRepository;
import com.cars.repository.PersonRepository;
import com.cars.repository.impl.CarRepositoryImpl;
import com.cars.repository.impl.PersonRepositoryImpl;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.Optional;

public class CarService {

    private final CarRepository carRepository = new CarRepositoryImpl();
    private final PersonRepository personRepository = new PersonRepositoryImpl();

    public void createCar(Car car) {
        executeInTransaction(session -> carRepository.save(car));
    }

    public Optional<Car> findById(String licenseId) {
        return executeInTransactionWithResult(session -> carRepository.findById(licenseId));
    }

    public List<Car> findAll() {
        return executeInTransactionWithResult(session -> carRepository.findAll());
    }

    public void deleteCar(String licenseId) {
        executeInTransaction(session -> {
            Optional<Car> found = carRepository.findById(licenseId);
            if (found.isEmpty()) {
                throw new IllegalArgumentException("Coche no encontrado: " + licenseId);
            }
            Car car = found.get();
            if (car.getPolicy() != null) {
                throw new IllegalStateException("No se puede borrar: el coche tiene una póliza activa.");
            }
            car.getAccidents().clear();
            carRepository.delete(car);
        });
    }

    public List<Car> findCarsWithoutPolicy() {
        return executeInTransactionWithResult(session -> carRepository.findCarsWithoutPolicy());
    }

    public List<Car> findCarsByAccidentLocation(String location) {
        return executeInTransactionWithResult(session -> carRepository.findCarsByAccidentLocation(location));
    }

    public List<Car> findCarsByYear(int year) {
        return executeInTransactionWithResult(session -> carRepository.findCarsByYear(year));
    }

    public Optional<Person> findOwner(String driverId) {
        return executeInTransactionWithResult(session -> personRepository.findById(driverId));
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
