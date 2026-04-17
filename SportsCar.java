// SportsCar — same dual inheritance pattern
public class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " ROARS to 100 in 3 seconds!");
    }

    @Override
    public void stop()       { System.out.println(brand + " sports car brakes hard."); }

    @Override
    public void gas()        { fuelLevel -= 20; System.out.println("Fuel: " + fuelLevel + "%"); }

    @Override
    public void honk()       { System.out.println("Sports horn blast!"); }

    @Override
    public void activateAC() { System.out.println("Sport AC on."); }

    @Override
    public void openTrunk()  { System.out.println("Small boot opened."); }
}