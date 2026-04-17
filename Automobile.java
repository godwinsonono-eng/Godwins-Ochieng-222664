// Interface — defines a CONTRACT that classes must follow
public interface Automobile {

    // Logical data (constants in interfaces)
    int NUMBER_OF_WHEELS = 4;
    String VEHICLE_TYPE   = "Automobile";

    // Methods — implementing class must provide the body
    void honk();
    void activateAC();
    void openTrunk();
}