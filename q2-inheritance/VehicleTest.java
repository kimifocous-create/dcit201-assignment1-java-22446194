// Name: Manaf Sulemani | Student ID: 22446194 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-2345-23", 15, 3.00, "Madina - Circle"),
            new Taxi("GW-3456-22", 10.00, true),
            new IntercityBus("AS-4567-21", 45, 40.00, "STC"),
            new VipBus("GE-5678-25", 33, 60.00, "VIP Jeoun", true)
        };
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
