package nithya_assignment;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

public class FleetService {
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<ServiceRecord> serviceRecords = new ArrayList<>();
    private List<FuelEntry> fuelEntries = new ArrayList<>();
    private Map<String, List<Duration>> downtimeLog = new HashMap<>();
    private Map<String, LocalDateTime> currentDowntimeStart = new HashMap<>();

    public void registerVehicle(Vehicle v) {
        vehicles.add(v);
        downtimeLog.putIfAbsent(v.getRegNo(), new ArrayList<>());
    }

    public FuelEntry logFuel(Vehicle v, double liters, double pricePerLiter,
                             long odometerAtFill, String station, LocalDate date) {
        FuelEntry fe = new FuelEntry(v, liters, pricePerLiter, odometerAtFill, station, date);
        fuelEntries.add(fe);
        try { v.updateOdometer(odometerAtFill); } catch (IllegalArgumentException e) {}
        return fe;
    }

    public FuelEntry logFuel(Vehicle v, double totalAmount,
                             long odometerAtFill, String station, LocalDate date) {
        FuelEntry fe = new FuelEntry(v, totalAmount, odometerAtFill, station, date);
        fuelEntries.add(fe);
        try { v.updateOdometer(odometerAtFill); } catch (IllegalArgumentException e) {}
        return fe;
    }

    public ServiceRecord addService(Vehicle v, String serviceType,
                                    double cost, LocalDate date, String notes) {
        ServiceRecord sr = new ServiceRecord(v, serviceType, cost, date, notes);
        serviceRecords.add(sr);
        v.setStatus("IN_SERVICE");
        v.setStatus("ACTIVE");
        return sr;
    }

    public void startDowntime(Vehicle v) {
        currentDowntimeStart.put(v.getRegNo(), LocalDateTime.now());
        v.setStatus("DOWN");
    }

    public void endDowntime(Vehicle v) {
        LocalDateTime start = currentDowntimeStart.remove(v.getRegNo());
        if (start != null) {
            Duration d = Duration.between(start, LocalDateTime.now());
            downtimeLog.get(v.getRegNo()).add(d);
        }
        v.setStatus("ACTIVE");
    }

    public Duration totalDowntime(Vehicle v) {
        List<Duration> downtimes = downtimeLog.getOrDefault(v.getRegNo(), Collections.emptyList());
        return downtimes.stream().reduce(Duration.ZERO, Duration::plus);
    }


    public double utilization(Vehicle v, Duration period) {
        if (period.isZero() || period.isNegative()) return 0.0;
        Duration dt = totalDowntime(v);
        long periodMin = period.toMinutes();
        long downMin = dt.toMinutes();
        long activeMin = Math.max(0, periodMin - downMin);
        return (activeMin * 100.0) / periodMin;
    }

    public double averageFleetUtilization(Duration period) {
        if (vehicles.isEmpty()) return 0.0;
        return vehicles.stream().mapToDouble(v -> utilization(v, period)).average().orElse(0.0);
    }

    public Map<String, Double> computeCostPerKmAll() {
        Map<String, Double> map = new HashMap<>();
        for (Vehicle v : vehicles) map.put(v.getRegNo(), v.operatingCostPerKm());
        return map;
    }

    public List<Vehicle> vehiclesDueForService(long thresholdKmBeforeDue) {
        List<Vehicle> due = new ArrayList<>();
        for (Vehicle v : vehicles) {
            long dueAt = v.nextServiceDueKm();
            long remaining = dueAt - v.getOdometerKm();
            if (remaining <= thresholdKmBeforeDue) due.add(v);
        }
        return due;
    }

    public Map<YearMonth, Double> monthlyFuelExpense() {
        Map<YearMonth, Double> map = new TreeMap<>();
        for (FuelEntry fe : fuelEntries) {
            YearMonth ym = YearMonth.from(fe.getDate());
            map.put(ym, map.getOrDefault(ym, 0.0) + fe.getTotalAmount());
        }
        return map;
    }

    public void printHealthReport() {
        System.out.println("=== FLEET HEALTH REPORT ===");
        System.out.println("Total vehicles: " + vehicles.size());
        long active = vehicles.stream().filter(v->"ACTIVE".equals(v.getStatus())).count();
        long inService = vehicles.stream().filter(v->"IN_SERVICE".equals(v.getStatus())).count();
        long down = vehicles.stream().filter(v->"DOWN".equals(v.getStatus())).count();
        System.out.println("Active: " + active + " InService: " + inService + " Down: " + down);
        Map<String, Long> serviceCounts = serviceRecords.stream()
                .collect(Collectors.groupingBy(ServiceRecord::getServiceType, Collectors.counting()));
        System.out.println("Service counts by type: " + serviceCounts);
        System.out.println("============================");
    }

    public List<Vehicle> getVehicles() { return vehicles; }
    public List<ServiceRecord> getServiceRecords() { return serviceRecords; }
    public List<FuelEntry> getFuelEntries() { return fuelEntries; }
}
