package com.eric.fleet_api_3.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity //tells Hibernate that this class represents a
//database table, when application starts it creates a table.
//one column per field, and every object as potential row.

public class Car {
    private String make;
    private String model;
    private int yearMade;
    private double fuelLevel;
    private int tripCounter;
    private int numSeats;
    @Id //Hibernate does not work on assumptions. Have to
    //identify which field will be the primary key.

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Lets database auto increment and create primary
    // key values.
    private Long id; //surrogate key, not added in
    //constructor because its internal assigned by database, not
    //external supplied at creation time.

    //adding surrogate key as a unique identifier instead of
    //a real one
    //Changing REAL unique identifier would become a structural
    //database operation and not just an update.
    //Surrogate keys uniquely and permanently identify the row.
    public Car(){
    //this no arg constructor which Jackson calls
    //gives every int field automatic default of 0 before object exists.
    //No arg instructor is needed because its never going near the
    //database, never being loaded, and never being touched by
    //@entity. Jackson just deseralizes JSON into it, controller reads
    //the fields, and its gone.

    }
    public Car(String carMake, String carModel, int madeYear, double fuel, int seats) {
        make = carMake;
        model = carModel;
        yearMade = madeYear;
        numSeats = seats;
        fuelLevel = fuel;
        if (madeYear < 1885) {
            throw new IllegalArgumentException("Cannot be before 1885");
        }

    }
    //getters and setters for each
    public Long getId() {
        return this.id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getMake() {
        return this.make;
    }
    public void setMake(String make) {
        this.make = make;
    }
    public String getModel() {
        return this.model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getYearMade() {
        return this.yearMade;
    }
    public void setYearMade(int yearMade) {
        this.yearMade = yearMade;
    }
    public double getFuelLevel() {
        return this.fuelLevel;
    }
    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }
    public int getTripCounter() {
        return this.tripCounter;
    }
    public void setTripCounter(int tripCounter) {
        this.tripCounter = tripCounter;
    }
    //getters and setters for number of setas
    public int getNumSeats() {
        return this.numSeats;
    }
    public void setNumSeats(int numSeats) {
        this.numSeats = numSeats;
    }

    public void startTrip() {
        if (getFuelLevel() > 10) {
            setFuelLevel(getFuelLevel() - 10);
            setTripCounter(getTripCounter()+ 1);
        } else {
            System.out.println("Not enough fuel to start a trip");
        }
    }

    //implementing service method
    public void service() {
        System.out.println("Car being serviced: " + getMake() + " " +getModel());

    }

    //refuel method, so amount of fuel wanted + fuelLevel
    public void refuel(double amount) {
        fuelLevel = amount + fuelLevel;
    }
    public void details(){
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year Made: " + yearMade);
        System.out.println("Fuel Level: " + fuelLevel);
        System.out.println("Total Trips Made: " + tripCounter);
        System.out.println("Number of seats: " + numSeats);
    }
}
