package nithya_assignment;
import java.time.LocalDate;
import java.util.*;

public class Vehicle {
    protected String regNo;
    protected String type;
    protected long odometerKm;
    protected String status;
    protected LocalDate lastServiceDate;
    protected int serviceIntervalKm;
    protected double totalOperatingCost = 0.0;

    public Vehicle(String regNo, String type, long odometerKm, String status, LocalDate lastServiceDate) {
        this.regNo = regNo;
        this.type = type;
        this.odometerKm = odometerKm;
        this.status = status;
        this.lastServiceDate = lastServiceDate;
        this.serviceIntervalKm = 10000;
    }

    public String getRegNo() { return regNo; }
    public String getType() { return type; }
    public long getOdometerKm() { return odometerKm; }
    public String getStatus() { return status; }
    public LocalDate getLastServiceDate() { return lastServiceDate; }

    public void updateOdometer(long newReading) {
        if (newReading < this.odometerKm) {
            throw new IllegalArgumentException("Odometer cannot go backwards.");
        }
        this.odometerKm = newReading;
    }

    public void setStatus(String newStatus) {
        List<String> allowed = Arrays.asList("ACTIVE", "IN_SERVICE", "DOWN");
        if (!allowed.contains(newStatus)) throw new IllegalArgumentException("Invalid status");
        this.status = newStatus;
    }

    public void addOperatingCost(double cost) {
        this.totalOperatingCost += cost;
    }

    public long nextServiceDueKm() { return this.odometerKm + serviceIntervalKm; }

    public double operatingCostPerKm() {
        if (odometerKm == 0) return 0.0;
        return totalOperatingCost / (double) odometerKm;
    }

    public double utilizationPct(long activeDays, long totalDays) {
        if (totalDays == 0) return 0.0;
        return (activeDays * 100.0) / totalDays;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] odometer=%d km status=%s lastService=%s",
                regNo, type, odometerKm, status, lastServiceDate);
    }
}
