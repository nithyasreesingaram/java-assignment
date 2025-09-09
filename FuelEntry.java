package nithya_assignment;
import java.time.LocalDate;

public class FuelEntry {
    private static long counter = 5000;
    private long entryId;
    private Vehicle vehicle;
    private double liters;
    private double pricePerLiter;
    private long odometerAtFill;
    private String station;
    private LocalDate date;
    private double totalAmount;

    public FuelEntry(Vehicle vehicle, double liters, double pricePerLiter,
                     long odometerAtFill, String station, LocalDate date) {
        this.entryId = ++counter;
        this.vehicle = vehicle;
        this.liters = liters;
        this.pricePerLiter = pricePerLiter;
        this.odometerAtFill = odometerAtFill;
        this.station = station;
        this.date = date;
        this.totalAmount = liters * pricePerLiter;

        vehicle.addOperatingCost(this.totalAmount);
    }

    // Overloaded constructor: totalAmount only
    public FuelEntry(Vehicle vehicle, double totalAmount, long odometerAtFill,
                     String station, LocalDate date) {
        this.entryId = ++counter;
        this.vehicle = vehicle;
        this.totalAmount = totalAmount;
        this.odometerAtFill = odometerAtFill;
        this.station = station;
        this.date = date;

        this.liters = 0.0;
        this.pricePerLiter = 0.0;

        vehicle.addOperatingCost(this.totalAmount);
    }

    public long getEntryId() { return entryId; }
    public Vehicle getVehicle() { return vehicle; }
    public double getLiters() { return liters; }
    public double getPricePerLiter() { return pricePerLiter; }
    public double getTotalAmount() { return totalAmount; }
    public long getOdometerAtFill() { return odometerAtFill; }
    public String getStation() { return station; }
    public LocalDate getDate() { return date; }

    public String summary() {
        return String.format("FUEL[%d] %s on %s at %s: %.2f L @ %.2f => $%.2f (odo=%d)",
                entryId, vehicle.getRegNo(), date, station, liters, pricePerLiter, totalAmount, odometerAtFill);
    }

    @Override
    public String toString() { return summary(); }
}
