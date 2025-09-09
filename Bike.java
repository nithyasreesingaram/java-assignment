package nithya_assignment;
import java.time.LocalDate;

public class Bike extends Vehicle {
    private double perKmMaintenanceFactor = 0.02;

    public Bike(String regNo, long odometerKm, LocalDate lastServiceDate) {
        super(regNo, "Bike", odometerKm, "ACTIVE", lastServiceDate);
        this.serviceIntervalKm = 5000;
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
