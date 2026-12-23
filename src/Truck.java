public class Truck extends Vehicle {
    private double capacity; // in tons
    private int numAxles;

    public Truck (String brand, int year, double capacity, int numAxles) {
        super(brand, year); // constructor chaining
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck " + brand + ": diesel engine started (capacity " + capacity
                + " t, " + numAxles + " axles)");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck " + brand + ": engine stopped");
    }
}
