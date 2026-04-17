public class Bus extends Vehicle {

    private int passengerCount;

    public Bus(String brand, int year, int passengers) {
        super(brand, year);
        this.passengerCount = passengers;
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " bus moves slowly with "
                + passengerCount + " passengers.");
    }

    @Override
    public void stop() {
        System.out.println(brand + " bus stops at a station.");
    }

    @Override
    public void gas() {
        fuelLevel -= 15;
        System.out.println("Bus fuel: " + fuelLevel + "%");
    }
}