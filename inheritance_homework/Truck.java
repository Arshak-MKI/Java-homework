package inheritance_homework;

/**
 * Subclass of {@link Car} representing a truck with a load capacity field defaulting to 0.
 */
public class Truck extends Car {

  private static final int DEFAULT_CAPACITY = 0;

  private int capacity;

  /**
   * Creates a {@code Truck} with default load capacity ({@code 0}), initializing {@link Car}
   * fields via {@code super(...)}.
   *
   * @param passengerCount number of passengers (minimum 2)
   * @param engineType single English letter ({@code a-z} or {@code A-Z})
   */
  public Truck(int passengerCount, char engineType) {
    super(passengerCount, engineType);
    this.capacity = DEFAULT_CAPACITY;
  }

  /**
   * Creates a {@code Truck} with specified passenger count, engine type, and load capacity.
   *
   * @param passengerCount number of passengers (minimum 2)
   * @param engineType single English letter ({@code a-z} or {@code A-Z})
   * @param capacity cargo capacity (non-negative; negative values default to 0)
   */
  public Truck(int passengerCount, char engineType, int capacity) {
    super(passengerCount, engineType);
    setCapacity(capacity);
  }

  /**
   * Returns the truck's cargo capacity.
   *
   * @return cargo capacity
   */
  public int getCapacity() {
    return capacity;
  }

  /**
   * Sets the truck's cargo capacity; negative values default to 0.
   *
   * @param capacity new cargo capacity
   */
  public void setCapacity(int capacity) {
    this.capacity = Math.max(DEFAULT_CAPACITY, capacity);
  }
}
