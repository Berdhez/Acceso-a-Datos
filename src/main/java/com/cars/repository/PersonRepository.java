package com.cars.repository;

import com.cars.model.Person;
import java.util.List;
import java.util.Optional;

public interface PersonRepository {
    void save(Person person);

    Optional<Person> findById(String driverId);

    List<Person> findAll();

    void delete(Person person);

    Optional<Person> findPersonWithMostCars();

    List<Person> findAllWithCarsAndPolicies();
}
