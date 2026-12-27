public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-4410-23", 8.0, true),
            new IntercityBus("GC-8821-22", 45, 20.0, "STC"),
            new VipBus("GT-9901-25", 36, 30.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle v : fleet) {
            System.out.printf("%s | Fare (%.0f km): GHS %.2f%n",
                v.getDetails(),
                distanceKm,
                v.calculateFare(distanceKm)
            );
        }
    }
}