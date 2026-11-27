package org.project1.service;

import org.project1.entity.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingService {
    public CustomerService customerService = new CustomerService();
    public VehicleService vehicleService = new VehicleService();
    public InvoiceService invoiceService = new InvoiceService();

    public void createInvoice(int customerId, int vehicleId, List<Integer> serviceIds) throws SQLException {
        if (serviceIds == null || serviceIds.isEmpty()) {
            System.out.println("No services selected. Invoice not created.");
            return;
        }
        for (int serviceId : serviceIds) {
            invoiceService.addInvoice(new Invoice(0, customerId, vehicleId, serviceId));
        }
        System.out.println("Invoice created : Successfully");
    }

    public void showAllInvoices() throws SQLException {
        List<Invoice> invoices = invoiceService.getAllInvoice();
        if (invoices.isEmpty()) {
            System.out.println("No invoices found.");
            return;
        }
        for (Invoice invoice : invoices) {
            System.out.println(invoice.toString());
        }
    }
}
