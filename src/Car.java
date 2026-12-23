public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // calls the constructor of Vehicle (constructor chaining)
        this.doors = doors;
        this.fuelType = fuelType;
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }

    // @Override = we replace the abstract method of Vehicle with our own version
    @Override
    public void startEngine() {
        // brand is protected in Vehicle, so we can use it here directly
        System.out.println("Car " + brand + ": engine started (" + fuelType + ", " + doors + " doors)");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + ": engine stopped");
    }
}
