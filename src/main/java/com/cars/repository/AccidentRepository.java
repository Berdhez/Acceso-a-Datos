package com.cars.repository;

import com.cars.model.Accident;
import java.util.List;
import java.util.Optional;

public interface AccidentRepository {
    void save(Accident accident);
    Optional<Accident> findById(String reportNumber);
    List<Accident> findAll();
    void delete(Accident accident);
    List<Accident> findByLocation(String location);
}
