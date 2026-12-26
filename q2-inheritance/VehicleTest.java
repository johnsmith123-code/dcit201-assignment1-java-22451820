// Name: Theophilus Yalley
// Student ID: 22451820
// Question 2: Inheritance
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),

            new Taxi("GR-5678-24", 4.0, true),

            new IntercityBus("GT-1111-25", 50, 20.0, "STC"),

            new VipBus("GT-2222-25", 30, 50.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println();
        }
    }
}