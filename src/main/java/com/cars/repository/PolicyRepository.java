package com.cars.repository;

import com.cars.model.Policy;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {
    void save(Policy policy);
    Optional<Policy> findById(String policyId);
    List<Policy> findAll();
    void delete(Policy policy);
}
