class Consumer {
    int consumerNumber;
    double units;
    static double rate = 5.50;

    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static double calculateBill(double units) {
        return units * rate;
    }

    void display() {
        System.out.println("Consumer: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill: Rs." + calculateBill(units)+"\n");
    }
}

public class Electricity {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Before Rate Change:\n\n");
        c1.display();
        c2.display();

        Consumer.rate = 6.50;

        System.out.println("After Rate Change:\n\n");
        c1.display();
        c2.display();

        System.out.println("Bill for 50 units: Rs." + Consumer.calculateBill(50));
    }
}