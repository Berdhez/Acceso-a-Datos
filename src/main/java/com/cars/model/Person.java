package com.cars.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PERSON_BH09")
public class Person {

    @Id
    @Column(name = "DRIVER_ID")
    private String driverId;

    @Column(name = "NAME")
    private String name;

    @Column(name = "ADDRESS")
    private String address;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Car> cars = new ArrayList<>();

    public Person() {}

    public Person(String driverId, String name, String address) {
        this.driverId = driverId;
        this.name = name;
        this.address = address;
    }

    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Car> getCars() { return cars; }
    public void setCars(List<Car> cars) { this.cars = cars; }

    @Override
    public String toString() {
        return "Person{driverId='" + driverId + "', name='" + name + "', address='" + address + "'}";
    }
}
