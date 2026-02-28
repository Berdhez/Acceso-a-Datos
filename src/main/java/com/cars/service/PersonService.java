package com.cars.service;

import com.cars.config.HibernateUtil;
import com.cars.model.Person;
import com.cars.repository.PersonRepository;
import com.cars.repository.impl.PersonRepositoryImpl;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.Optional;

public class PersonService {

    private final PersonRepository personRepository = new PersonRepositoryImpl();

    public void createPerson(Person person) {
        executeInTransaction(session -> personRepository.save(person));
    }

    public Optional<Person> findById(String driverId) {
        return executeInTransactionWithResult(session -> personRepository.findById(driverId));
    }

    public List<Person> findAll() {
        return executeInTransactionWithResult(session -> personRepository.findAll());
    }

    public void deletePerson(String driverId) {
        executeInTransaction(session -> {
            Optional<Person> found = personRepository.findById(driverId);
            if (found.isEmpty()) {
                throw new IllegalArgumentException("Persona no encontrada: " + driverId);
            }
            Person person = found.get();
            boolean anyCarHasPolicy = person.getCars().stream()
                    .anyMatch(car -> car.getPolicy() != null);
            if (anyCarHasPolicy) {
                throw new IllegalStateException("No se puede borrar: algún coche de esta persona tiene póliza activa.");
            }
            person.getCars().forEach(car -> car.getAccidents().clear());
            personRepository.delete(person);
        });
    }

    public Optional<Person> findPersonWithMostCars() {
        return executeInTransactionWithResult(session -> personRepository.findPersonWithMostCars());
    }

    public List<Person> findDeletablePersons() {
        return executeInTransactionWithResult(session -> personRepository.findAllWithCarsAndPolicies().stream()
                .filter(p -> p.getCars().stream().noneMatch(c -> c.getPolicy() != null))
                .toList());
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
