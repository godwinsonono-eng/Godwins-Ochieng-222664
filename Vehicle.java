// Abstract class — cannot be instantiated directly
public abstract class Vehicle {

    // Data fields (your choice of data)
    protected String brand;
    protected int year;
    protected double fuelLevel;

    // Constructor
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year  = year;
        this.fuelLevel = 100.0;
    }

    // Abstract methods — subclasses MUST implement these
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    // Regular (non-abstract) method shared by all subclasses
    public String getInfo() {
        return year + " " + brand;
    }
}