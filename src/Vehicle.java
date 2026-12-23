public abstract class Vehicle {
    // protected: visible inside this class, in subclasses and in the same package
    protected String brand;
    protected int year;

    // private: only this class can use it directly (composition: a vehicle has a driver)
    private Driver driver;

    // constructor: sets brand and year
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.driver = null; // no driver at the beginning
    }

    // abstract methods: no body here, every subclass MUST write its own version
    public abstract void startEngine();

    public abstract void stopEngine();

    // concrete method: has a body, all subclasses get it automatically
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    // getters
    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    // driver methods
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    // no access modifier = default (package-private): visible only in the same package
    boolean hasDriver() {
        return driver != null;
    }

    // prints driver information, safe when there is no driver (null)
    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: not assigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
