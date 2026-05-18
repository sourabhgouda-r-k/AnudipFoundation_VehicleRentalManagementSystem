package model;

public class Vehicle {

    private int vehicleId;
    private String vehicleName;
    private String brand;
    private String model;
    private String vehicleType;
    private double rentalPricePerDay;
    private String availabilityStatus;
    private String fuelType;
    private String registrationNumber;

    // Default Constructor
    public Vehicle() {

    }

    // Parameterized Constructor
    public Vehicle(String vehicleName,
                   String brand,
                   String model,
                   String vehicleType,
                   double rentalPricePerDay,
                   String availabilityStatus,
                   String fuelType,
                   String registrationNumber) {

        this.vehicleName = vehicleName;
        this.brand = brand;
        this.model = model;
        this.vehicleType = vehicleType;
        this.rentalPricePerDay = rentalPricePerDay;
        this.availabilityStatus = availabilityStatus;
        this.fuelType = fuelType;
        this.registrationNumber = registrationNumber;
    }

    // Getters and Setters

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}