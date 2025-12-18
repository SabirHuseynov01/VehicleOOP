public class Car extends Vehicle {
    String engineType;
    int doors;

    Car(String brand, String model, int year, double basePrice, String engineType, int doors) {
        super(brand, model, year, basePrice);
        this.engineType = engineType;
        this.doors = doors;
    }


    double getCalculateBasePrice() {
        return getCalculateBasePrice() + doors * 500;
    }
}

