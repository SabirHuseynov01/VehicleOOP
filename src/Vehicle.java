public class Vehicle {
    String brand;
    String model;
    int year;
    double basePrice;


    Vehicle(String brand, String model, int year, double basePrice) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.basePrice = basePrice;

    }


    void printInfo() {
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Year : " + year);
        System.out.println("Base Price : " + basePrice);

    }

    double getCalculateBasePrice() {
        return basePrice;
    }
}

