package nithya_assignment;
import java.time.LocalDate;

public class Truck extends Vehicle {
    private double perKmMaintenanceFactor = 0.12;

    public Truck(String regNo, long odometerKm, LocalDate lastServiceDate) {
        super(regNo, "Truck", odometerKm, "ACTIVE", lastServiceDate);
        this.serviceIntervalKm = 15000;
    }

    @Override
    public long nextServiceDueKm() {
        return this.odometerKm + serviceIntervalKm;
    }

    @Override
    public double operatingCostPerKm() {
        return perKmMaintenanceFactor + super.operatingCostPerKm();
    }
}
