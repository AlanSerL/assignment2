public class Main {
    public static void main(String[] args) {
        // 1. create vehicles of different types
        Car car1 = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);
        Car car2 = new Car("BMW", 2022, 2, "Electric"); // this car will have no driver

        // 2. create drivers
        Driver driver1 = new Driver("Aigerim Nurlanova", "KZ-1001");
        Driver driver2 = new Driver("Daniyar Sadykov", "KZ-2002");

        // 3. assign drivers to vehicles
        // driver1 is used by two vehicles (aggregation)
        car1.setDriver(driver1);
        truck.setDriver(driver1);
        moto.setDriver(driver2);
        // car2 has no driver on purpose, to test null handling

        // 4. array of Vehicle: one array stores different types (car, motorcycle, truck)
        Vehicle[] vehicles = {car1, moto, truck, car2};

        // 5. loop through the array
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("=== Vehicle " + (i + 1) + " ===");
            vehicles[i].startEngine();   // each object runs its own version (polymorphism)
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            // 6. driver info for each vehicle
            vehicles[i].displayDriverInfo();
            System.out.println();
        }

        // Simple checks (tests)
        System.out.println("=== Tests ===");
        // constructor chaining: brand and year were set by super(brand, year)
        if (car1.getBrand().equals("Toyota") && car1.getYear() == 2020) {
            System.out.println("PASS: Car constructor calls super(brand, year)");
        } else {
            System.out.println("FAIL: Car constructor");
        }
        if (truck.getBrand().equals("Volvo") && truck.getNumAxles() == 3) {
            System.out.println("PASS: Truck constructor calls super(brand, year)");
        } else {
            System.out.println("FAIL: Truck constructor");
        }
        if (moto.getBrand().equals("Yamaha") && !moto.hasSidecar()) {
            System.out.println("PASS: Motorcycle constructor calls super(brand, year)");
        } else {
            System.out.println("FAIL: Motorcycle constructor");
        }
        // aggregation: one driver, two vehicles
        if (car1.getDriver() == truck.getDriver()) {
            System.out.println("PASS: one Driver is shared by Car and Truck");
        } else {
            System.out.println("FAIL: shared driver");
        }
        // null safety
        if (!car2.hasDriver()) {
            System.out.println("PASS: vehicle without driver is handled (no crash)");
        } else {
            System.out.println("FAIL: null driver");
        }
        // array stores all vehicle types
        if (vehicles.length == 4 && vehicles[1] == moto && vehicles[2] == truck) {
            System.out.println("PASS: array stores different vehicle types");
        } else {
            System.out.println("FAIL: array");
        }
    }
}
