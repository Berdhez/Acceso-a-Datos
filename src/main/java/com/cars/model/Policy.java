package com.cars.model;

import jakarta.persistence.*;

@Entity
@Table(name = "POLICY_BH09")
public class Policy {

    @Id
    @Column(name = "POLICY_ID")
    private String policyId;

    @OneToOne
    @JoinColumn(name = "LICENSE_ID", unique = true)
    private Car car;

    public Policy() {}

    public Policy(String policyId, Car car) {
        this.policyId = policyId;
        this.car = car;
    }

    public String getPolicyId() { return policyId; }
    public void setPolicyId(String policyId) { this.policyId = policyId; }

    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }

    @Override
    public String toString() {
        return "Policy{policyId='" + policyId + "', licenseId='" + (car != null ? car.getLicenseId() : "null") + "'}";
    }
}
