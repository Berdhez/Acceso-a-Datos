package com.cars.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ACCIDENT_BH09")
public class Accident {

    @Id
    @Column(name = "REPORT_NUMBER")
    private String reportNumber;

    @Column(name = "LOCATION")
    private String location;

    @ManyToMany(mappedBy = "accidents")
    private List<Car> cars = new ArrayList<>();

    public Accident() {}

    public Accident(String reportNumber, String location) {
        this.reportNumber = reportNumber;
        this.location = location;
    }

    public String getReportNumber() { return reportNumber; }
    public void setReportNumber(String reportNumber) { this.reportNumber = reportNumber; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public List<Car> getCars() { return cars; }
    public void setCars(List<Car> cars) { this.cars = cars; }

    @Override
    public String toString() {
        return "Accident{reportNumber='" + reportNumber + "', location='" + location + "'}";
    }
}
