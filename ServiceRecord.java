package nithya_assignment;
import java.time.LocalDate;

public class ServiceRecord {
    private static long counter = 1000;
    private long recordId;
    private Vehicle vehicle;
    private String serviceType;
    private double cost;
    private LocalDate date;
    private String notes;

    public ServiceRecord(Vehicle vehicle, String serviceType, double cost, LocalDate date, String notes) {
        this.recordId = ++counter;
        this.vehicle = vehicle;
        this.serviceType = serviceType;
        this.cost = cost;
        this.date = date;
        this.notes = notes;

        vehicle.addOperatingCost(cost);
        vehicle.lastServiceDate = date;
    }

    public long getRecordId() { return recordId; }
    public Vehicle getVehicle() { return vehicle; }
    public String getServiceType() { return serviceType; }
    public double getCost() { return cost; }
    public LocalDate getDate() { return date; }
    public String getNotes() { return notes; }

    public String summary() {
        return String.format("SVC[%d] %s on %s for %s: $%.2f",
                recordId, serviceType, date, vehicle.getRegNo(), cost);
    }

    @Override
    public String toString() { return summary(); }
}
