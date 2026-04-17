public class Main {

    public static void main(String[] args) {

        // Create a Sedan instance
        Sedan myCar = new Sedan("Toyota", 2022);

        System.out.println(" OVERRIDING demo ");
        myCar.accelerate();

        // Compare with Motorcycle — same method name, different behaviour
        Vehicle bike = new Motorcycle("Yamaha", 2021);
        bike.accelerate();

        System.out.println("\n OVERLOADING demo ");
        myCar.accelerate();
        myCar.accelerate(60);
        myCar.accelerate(60, "sport");

        System.out.println("\n Interface methods ");
        myCar.honk();
        myCar.activateAC();
        myCar.openTrunk();
    }
}