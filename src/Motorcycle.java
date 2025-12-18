public class Motorcycle extends Vehicle {
    int engineVolume;
    boolean hasSidecar;

    Motorcycle(String brand, String model, int year, double basePrice, int engineVolume, boolean b) {
        super(brand, model, year, basePrice);
        this.engineVolume = engineVolume;
        this.hasSidecar = hasSidecar;
    }

    double getCalculateBasePrice() {
        if (hasSidecar) {
            return getCalculateBasePrice() + 1000;
        } else {
            return getCalculateBasePrice();
        }
    }
}
