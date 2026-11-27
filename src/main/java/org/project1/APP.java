package org.project1;

import org.project1.entity.Customer;
import org.project1.entity.Vehicle;
import org.project1.service.BillingService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class APP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BillingService service = new BillingService();
        while (true) {
            System.out.print(" | 1. Add Customer with vehicle  \n2. Generate Invoice \n3. Show Invoice \n4. Exit | -> ");
            Integer ch = readInt(sc);
            if (ch == null) {
                continue;
            }
            try {
                switch (ch) {
                    case 1:
                        System.out.print("Enter Customer Name:");
                        String name = sc.nextLine().trim();
                        System.out.print("Enter Customer Phone No: ");
                        String phone = sc.nextLine().trim();
                        Customer customer = new Customer(0, name, phone);
                        service.customerService.addCustomer(customer);

                        System.out.print("Enter vehicle number: ");
                        String num = sc.nextLine().trim();
                        System.out.print("Enter vehicle model: ");
                        String model = sc.nextLine().trim();

                        Vehicle vehicle = new Vehicle(0, customer.getId(), num, model);
                        service.vehicleService.addVehicle(vehicle);
                        System.out.println("Customer and vehicle added successfully (Customer ID: "
                                + customer.getId() + ", Vehicle ID: " + vehicle.getId() + ")");
                        break;
                    case 2:
                        System.out.print("Enter Customer Id:");
                        Integer cid = readInt(sc);
                        if (cid == null) break;
                        System.out.print("Enter vehicle Id:");
                        Integer vid = readInt(sc);
                        if (vid == null) break;
                        System.out.print("Enter number of services:");
                        Integer n = readInt(sc);
                        if (n == null) break;
                        List<Integer> sid = new ArrayList<>();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter Service id:");
                            Integer serviceId = readInt(sc);
                            if (serviceId != null) {
                                sid.add(serviceId);
                            }
                        }
                        service.createInvoice(cid, vid, sid);
                        break;
                    case 3:
                        service.showAllInvoices();
                        break;
                    case 4:
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice");
                        break;
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static Integer readInt(Scanner sc) {
        if (!sc.hasNextLine()) {
            System.exit(0);
        }
        String line = sc.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + line);
            return null;
        }
    }
}
