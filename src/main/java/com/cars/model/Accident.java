package com.cars.model;

import jakarta.persistence.*;
import java.time.LocalDate;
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

    @Column(name = "DATE")
    private LocalDate date;

    @ManyToMany(mappedBy = "accidents")
    private List<Car> cars = new ArrayList<>();

    public Accident() {}

    public Accident(String reportNumber, String location, LocalDate date) {
        this.reportNumber = reportNumber;
        this.location = location;
        this.date = date;
    }

    public String getReportNumber() { return reportNumber; }
    public void setReportNumber(String reportNumber) { this.reportNumber = reportNumber; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public List<Car> getCars() { return cars; }
    public void setCars(List<Car> cars) { this.cars = cars; }

    @Override
    public String toString() {
        return "Accident{reportNumber='" + reportNumber + "', location='" + location + "', date=" + date + "}";
    }
}
