class Vehicle {
    String registrationNumber;
    String vehicleType;

    static int count = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        count++;
    }

    void display() {
        System.out.println(registrationNumber + " " + vehicleType);
    }

    static boolean sameCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }
}

public class VehicleManagement{
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.totalVehicles();

        System.out.println("v1 and v2 same category: " + Vehicle.sameCategory(v1, v2));

        System.out.println("v1 and v3 same category: " + Vehicle.sameCategory(v1, v3));
    }
}