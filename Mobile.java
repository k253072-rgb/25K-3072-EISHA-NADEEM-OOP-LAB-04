package LabTasks04;

class Mobile {
    String brand;
    String model;
    double price;

    public Mobile(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public Mobile(String brand, String model) {
        this(brand, model, 30000);
    }

    public Mobile() {
        this("Unknown Brand", "Standard Model", 20000);
    }

    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();
    }
    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile("Samsung", "Galaxy A15");
        Mobile m3 = new Mobile("Apple", "iPhone 15", 250000);

        m1.display();
        m2.display();
        m3.display();
    }
}
