// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
        new Trotro("GR-1234-24", 15, 10.0, "Accra-Kasoa"),
        new Taxi("GR-5678-24", 20.0, true),
        new IntercityBus("GR-9012-24", 50, 30.0, "STC"),
        new VipBus("GR-3456-24", 40, 50.0, "VIP Transport", true)
        };
    
    for (Vehicle vehicle : vehicles) {
    System.out.println(vehicle.getDetails());
    System.out.println("Fare for 20 km: GHS " + vehicle.calculateFare(20));
    System.out.println("-------------------------");
}
    
}
}