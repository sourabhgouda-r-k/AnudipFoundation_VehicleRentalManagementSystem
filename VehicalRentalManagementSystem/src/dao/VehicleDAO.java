package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Vehicle;
import util.DBConnection;

public class VehicleDAO {

    public boolean addVehicle(Vehicle vehicle) {

        String query =
                "INSERT INTO vehicles(vehicle_name, brand, model, vehicle_type, rental_price_per_day, availability_status, fuel_type, registration_number, added_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, CURDATE())";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, vehicle.getVehicleName());
            pst.setString(2, vehicle.getBrand());
            pst.setString(3, vehicle.getModel());
            pst.setString(4, vehicle.getVehicleType());
            pst.setDouble(5, vehicle.getRentalPricePerDay());
            pst.setString(6, vehicle.getAvailabilityStatus());
            pst.setString(7, vehicle.getFuelType());
            pst.setString(8, vehicle.getRegistrationNumber());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public ArrayList<Vehicle> getAllVehicles() {

    ArrayList<Vehicle> vehicleList = new ArrayList<>();

    String query = "SELECT * FROM vehicles";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst = con.prepareStatement(query);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {

            Vehicle vehicle = new Vehicle();

            vehicle.setVehicleId(
                    rs.getInt("vehicle_id")
            );

            vehicle.setVehicleName(
                    rs.getString("vehicle_name")
            );

            vehicle.setBrand(
                    rs.getString("brand")
            );

            vehicle.setModel(
                    rs.getString("model")
            );

            vehicle.setVehicleType(
                    rs.getString("vehicle_type")
            );

            vehicle.setRentalPricePerDay(
                    rs.getDouble("rental_price_per_day")
            );

            vehicle.setAvailabilityStatus(
                    rs.getString("availability_status")
            );

            vehicle.setFuelType(
                    rs.getString("fuel_type")
            );

            vehicle.setRegistrationNumber(
                    rs.getString("registration_number")
            );

            vehicleList.add(vehicle);
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return vehicleList;
}
public Vehicle searchVehicleById(int vehicleId) {

    String query =
            "SELECT * FROM vehicles WHERE vehicle_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst =
                con.prepareStatement(query);

        pst.setInt(1, vehicleId);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            Vehicle vehicle = new Vehicle();

            vehicle.setVehicleId(
                    rs.getInt("vehicle_id")
            );

            vehicle.setVehicleName(
                    rs.getString("vehicle_name")
            );

            vehicle.setBrand(
                    rs.getString("brand")
            );

            vehicle.setModel(
                    rs.getString("model")
            );

            vehicle.setVehicleType(
                    rs.getString("vehicle_type")
            );

            vehicle.setRentalPricePerDay(
                    rs.getDouble("rental_price_per_day")
            );

            vehicle.setAvailabilityStatus(
                    rs.getString("availability_status")
            );

            vehicle.setFuelType(
                    rs.getString("fuel_type")
            );

            vehicle.setRegistrationNumber(
                    rs.getString("registration_number")
            );

            return vehicle;
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return null;
}
public boolean updateVehicle(
        int vehicleId,
        double newPrice,
        String newStatus) {

    String query =
            "UPDATE vehicles SET rental_price_per_day = ?, availability_status = ? WHERE vehicle_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst =
                con.prepareStatement(query);

        pst.setDouble(1, newPrice);

        pst.setString(2, newStatus);

        pst.setInt(3, vehicleId);

        int rows = pst.executeUpdate();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

public boolean deleteVehicle(int vehicleId) {

    String query =
            "DELETE FROM vehicles WHERE vehicle_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst =
                con.prepareStatement(query);

        pst.setInt(1, vehicleId);

        int rows = pst.executeUpdate();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

public boolean updateVehicleStatus(
        int vehicleId,
        String status) {

    String query =
            "UPDATE vehicles SET availability_status = ? WHERE vehicle_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst =
                con.prepareStatement(query);

        pst.setString(1, status);

        pst.setInt(2, vehicleId);

        int rows = pst.executeUpdate();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

}