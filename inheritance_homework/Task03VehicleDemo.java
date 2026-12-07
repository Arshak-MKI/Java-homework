package inheritance_homework;

/**
 * Demonstrates {@link Car} and {@link Truck} inheritance, validation rules, and accessors.
 */
public class Task03VehicleDemo {

  /**
   * Runs the vehicle inheritance demonstration.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    Car car = new Car(1, 'D');
    System.out.println(
        "Car -> passengers: " + car.getPassengerCount() + ", engineType: " + car.getEngineType());

    Truck defaultTruck = new Truck(3, 'E');
    System.out.println(
        "Default Truck -> passengers: "
            + defaultTruck.getPassengerCount()
            + ", engineType: "
            + defaultTruck.getEngineType()
            + ", capacity: "
            + defaultTruck.getCapacity());

    defaultTruck.setCapacity(1200);
    System.out.println("Updated Truck capacity: " + defaultTruck.getCapacity());
  }
}
