package org.project1.service;

import org.project1.config.DbConfig;
import org.project1.entity.Invoice;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {
    public void addInvoice(Invoice invoice) throws SQLException {
        String sql = "insert into invoices(customer_id,vehicle_id,service_id) values(?,?,?)";
        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, invoice.getCustomerId());
            ps.setInt(2, invoice.getVehicleId());
            ps.setInt(3, invoice.getServiceId());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    invoice.setId(keys.getInt(1));
                }
            }
        }
    }

    public List<Invoice> getAllInvoice() throws SQLException {
        List<Invoice> list = new ArrayList<>();
        try (Connection con = DbConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("select * from invoices")) {
            while (rs.next()) {
                list.add(new Invoice(rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getInt("vehicle_id"),
                        rs.getInt("service_id")));
            }
        }
        return list;
    }
}
