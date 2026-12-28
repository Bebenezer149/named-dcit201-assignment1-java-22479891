// Name: Ebenezer Baidoo | Student ID: 22479891 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina to Circle"),
            new Taxi("GR-5678-24", 10.0, true),
            new IntercityBus("AS-1111-25", 40, 20.0, "STC"),
            new VipBus("AS-2222-25", 30, 30.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n", vehicle.calculateFare(20));
        }
    }
}
