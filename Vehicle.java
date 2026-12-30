// Base class for all vehicles. It cannot be created directly.
public abstract class Vehicle {
    protected String brand;   // visible in subclasses
    private int year;
    private Driver driver;    // aggregation: the driver exists independently

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    // default (package-private) access
    Driver getDriver() {
        return driver;
    }

    void setDriver(Driver driver) {
        this.driver = driver;
    }
}