public class Main {
    static void main(String[] args) {
        Car car = new Car("McLaren", "Senna", 2018, 1200000,
                "Twin-Turbocharged V8", 2);
        car.printInfo();
        System.out.println("Final price: " + car.getCalculateBasePrice());
        System.out.println();

        Motorcycle motorcycle = new Motorcycle("Ducati", "Panigale V4", 2020, 150000, 110, false);
        motorcycle.printInfo();
        System.out.println("Final price: " + motorcycle.getCalculateBasePrice());
        System.out.println();

        Truck truck = new Truck("Scania", "R480", 2004, 500000, 12000, 8000);
        truck.printInfo();
        System.out.println("Final price: " + truck.getCalculateBasePrice());
        System.out.println();

        Vehicle v = new Car("BMW", "M5 F90", 2018, 150000, "petrol", 4);

        v.printInfo();

        System.out.println("Casted final price: " + ((Car) v).getCalculateBasePrice());
    }
}

