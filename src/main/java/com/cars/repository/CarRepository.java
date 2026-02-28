package com.cars.repository;

import com.cars.model.Car;
import java.util.List;
import java.util.Optional;

public interface CarRepository {
    void save(Car car);

    Optional<Car> findById(String licenseId);

    List<Car> findAll();

    void delete(Car car);

    List<Car> findCarsWithoutPolicy();

    List<Car> findCarsByAccidentLocation(String location);

    List<Car> findCarsByYear(int year);
}
