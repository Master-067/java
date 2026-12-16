class Product {
    protected int id;
    protected String name;
    protected double price;

    Product(int id,String name,double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {

    int warrantyMonths;
    String brand;

    ElectronicProduct(int id,String name,
                      double price,
                      int warrantyMonths,
                      String brand) {

        super(id,name,price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {

    int ram;
    int storage;
    int battery;

    Smartphone(int id,String name,double price,
               int warrantyMonths,String brand,
               int ram,int storage,int battery) {

        super(id,name,price,warrantyMonths,brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() - 2000;
    }
}

public class Shopping {
    public static void main(String[] args) {

        Smartphone s =
            new Smartphone(
                    1,
                    "Galaxy S",
                    50000,
                    24,
                    "Samsung",
                    8,
                    128,
                    5000);

        System.out.println(
                "Final Price: " +
                        s.finalPrice());
    }
}