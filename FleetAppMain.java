package nithya_assignment;
import java.time.*;
import java.util.*;

public class FleetAppMain {
    public static void main(String[] args) throws InterruptedException {
        FleetService fleet = new FleetService();

        Vehicle car1 = new Car("CAR-1001", 12000, LocalDate.of(2024, 8, 1));
        Vehicle truck1 = new Truck("TRK-2001", 48000, LocalDate.of(2024, 3, 10));
        Vehicle bike1 = new Bike("BIK-3001", 4200, LocalDate.of(2024, 12, 1));
        Vehicle car2 = new Car("CAR-1002", 9000, LocalDate.of(2025, 2, 20));

        fleet.registerVehicle(car1);
        fleet.registerVehicle(truck1);
        fleet.registerVehicle(bike1);
        fleet.registerVehicle(car2);

        System.out.println("Registered vehicles:");
        for (Vehicle v : fleet.getVehicles()) System.out.println("  - " + v);

        fleet.logFuel(car1, 45.0, 1.5, 12050, "Shell Downtown", LocalDate.of(2025, 6, 5));
        fleet.logFuel(truck1, 200.0, 1.25, 48250, "BigFuel Depot", LocalDate.of(2025, 6, 6));
        fleet.logFuel(bike1, 8.0, 1.35, 4210, "MiniPump", LocalDate.of(2025, 6, 7));
        fleet.logFuel(car2, 60.0, 9050, "QuickFuel", LocalDate.of(2025, 6, 8));

        fleet.addService(car1, "Oil Change", 120.0, LocalDate.of(2025, 5, 20), "Changed filter");
        fleet.addService(truck1, "Brake Overhaul", 1500.0, LocalDate.of(2025, 4, 15), "Replaced pads");
        fleet.addService(bike1, "Chain & Tune", 45.0, LocalDate.of(2025, 3, 5), "Adjusted tension");

        fleet.startDowntime(truck1);
        Thread.sleep(50);
        fleet.endDowntime(truck1);

        System.out.println("\nCost per km:");
        fleet.computeCostPerKmAll().forEach((reg, cost) ->
                System.out.printf("  %s -> $%.4f per km%n", reg, cost));

        System.out.println("\nService due alerts (within 2000 km):");
        List<Vehicle> dueSoon = fleet.vehiclesDueForService(2000);
        for (Vehicle v : dueSoon) {
            System.out.printf("  %s due at %d km%n", v.getRegNo(), v.nextServiceDueKm());
        }

        Duration period = Duration.ofDays(30);
        System.out.println("\nUtilization (last 30 days):");
        for (Vehicle v : fleet.getVehicles()) {
            System.out.printf("  %s -> %.2f%%%n", v.getRegNo(), fleet.utilization(v, period));
        }
        System.out.printf("Average fleet utilization: %.2f%%%n", fleet.averageFleetUtilization(period));

        System.out.println("\nMonthly fuel expenses:");
        fleet.monthlyFuelExpense().forEach((ym, cost) ->
                System.out.printf("  %s -> $%.2f%n", ym, cost));

        fleet.printHealthReport();

        System.out.println("\nService records:");
        for (ServiceRecord sr : fleet.getServiceRecords()) System.out.println("  " + sr);

        System.out.println("\nFuel entries:");
        for (FuelEntry fe : fleet.getFuelEntries()) System.out.println("  " + fe);

        System.out.println("\nAttempting invalid odometer rollback:");
        try {
            car1.updateOdometer(10000);
        } catch (IllegalArgumentException ex) {
            System.out.println("  Caught exception: " + ex.getMessage());
        }

        System.out.println("\nDemo complete.");
    }
}
