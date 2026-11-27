package org.project1.service;

import org.project1.config.DbConfig;
import org.project1.entity.Vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleService {
    public void addVehicle(Vehicle vehicle) throws SQLException {
        String sql = "insert into vehicles(customer_id, number_plate, model) values(?, ?, ?)";
        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, vehicle.getCustomerId());
            ps.setString(2, vehicle.getNumberPlate());
            ps.setString(3, vehicle.getModel());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    vehicle.setId(keys.getInt(1));
                }
            }
        }
    }

    public List<Vehicle> getAllVehicles() throws SQLException {
        List<Vehicle> list = new ArrayList<>();
        String sql = "select * from vehicles";
        try (Connection con = DbConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Vehicle(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getString("number_plate"),
                        rs.getString("model")));
            }
        }
        return list;
    }
}
