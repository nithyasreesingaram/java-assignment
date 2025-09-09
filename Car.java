package nithya_assignment;
import java.time.LocalDate;

public class Car extends Vehicle {
    private double perKmMaintenanceFactor = 0.05;

    public Car(String regNo, long odometerKm, LocalDate lastServiceDate) {
        super(regNo, "Car", odometerKm, "ACTIVE", lastServiceDate);
        this.serviceIntervalKm = 10000;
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
