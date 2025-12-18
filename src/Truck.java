public class Truck extends Vehicle {
    double loadCapacity;
    int axles;

    Truck(String brand, String model, int year, double basePrice, double loadCapacity, int axles) {
        super(brand, model, year, basePrice);
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    double getCalculateBasePrice() {
        return getCalculateBasePrice() + loadCapacity * 1500 + axles * 800;
    }
}

