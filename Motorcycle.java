// Motorcycle extends Vehicle — overrides all abstract methods
public class Motorcycle extends Vehicle {

    public Motorcycle(String brand, int year) {
        super(brand, year); // calls Vehicle constructor
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " motorcycle revs up!");
    }

    @Override
    public void stop() {
        System.out.println(brand + " motorcycle brakes.");
    }

    @Override
    public void gas() {
        fuelLevel -= 5;
        System.out.println("Fuel: " + fuelLevel + "%");
    }
}
