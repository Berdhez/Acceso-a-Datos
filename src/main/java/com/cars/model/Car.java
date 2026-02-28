package com.cars.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "CAR_BH09")
public class Car {

    @Id
    @Column(name = "LICENSE_ID")
    private String licenseId;

    @Column(name = "MODEL")
    private String model;

    @Column(name = "YEAR")
    private int year;

    @ManyToOne
    @JoinColumn(name = "DRIVER_ID")
    private Person owner;

    @OneToOne(mappedBy = "car", cascade = CascadeType.ALL)
    private Policy policy;

    @ManyToMany
    @JoinTable(
        name = "PARTICIPATED_BH09",
        joinColumns = @JoinColumn(name = "LICENSE_ID"),
        inverseJoinColumns = @JoinColumn(name = "REPORT_NUMBER")
    )
    private List<Accident> accidents = new ArrayList<>();

    public Car() {}

    public Car(String licenseId, String model, int year, Person owner) {
        this.licenseId = licenseId;
        this.model = model;
        this.year = year;
        this.owner = owner;
    }

    public String getLicenseId() { return licenseId; }
    public void setLicenseId(String licenseId) { this.licenseId = licenseId; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public Person getOwner() { return owner; }
    public void setOwner(Person owner) { this.owner = owner; }

    public Policy getPolicy() { return policy; }
    public void setPolicy(Policy policy) { this.policy = policy; }

    public List<Accident> getAccidents() { return accidents; }
    public void setAccidents(List<Accident> accidents) { this.accidents = accidents; }

    @Override
    public String toString() {
        return "Car{licenseId='" + licenseId + "', model='" + model + "', year=" + year
                + ", ownerId='" + (owner != null ? owner.getDriverId() : "null") + "'}";
    }
}
