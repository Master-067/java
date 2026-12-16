class Vehicle {
    protected String regNo;
    protected String brand;
    protected double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle Placeholder Created");
    }

    Vehicle(String regNo,
            String brand,
            double rentPerDay) {

        System.out.println("Vehicle Created");
        this.regNo = regNo;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle v) {
        System.out.println("Vehicle Cloned");
        this.regNo = v.regNo;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car(String regNo, String brand,
        double rentPerDay,
        int seats, boolean ac) {

        super(regNo, brand, rentPerDay);
        System.out.println("Car Created");

        this.seats = seats;
        this.ac = ac;
    }

    double calculateRent(int days) {

        double total = rentPerDay * days;

        if(ac)
            total += total * 0.10;

        return total;
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Car c =
            new Car("TN01AB1234",
                    "Toyota",
                    2000,
                    5,
                    true);

        System.out.println(
                c.calculateRent(5));
    }
}