public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year); // constructor chaining
        this.hasSidecar = hasSidecar;
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    @Override
    public void startEngine() {
        if (hasSidecar) {
            System.out.println("Motorcycle " + brand + ": engine started (with sidecar)");
        } else {
            System.out.println("Motorcycle " + brand + ": engine started (no sidecar)");
        }
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + ": engine stopped");
    }
}
