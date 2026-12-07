package inheritance_homework;

/**
 * Represents a car with validated passenger count (at least 2) and a single-letter engine type.
 */
public class Car {

  private static final int MIN_PASSENGER_COUNT = 2;
  private static final char DEFAULT_ENGINE_TYPE = 'G';

  private int passengerCount;
  private char engineType;

  /**
   * Creates a {@code Car} with validated passenger count and engine type.
   *
   * @param passengerCount number of passengers (values less than 2 default to 2)
   * @param engineType single ASCII letter ({@code 'a'-'z'} or {@code 'A'-'Z'})
   */
  public Car(int passengerCount, char engineType) {
    setPassengerCount(passengerCount);
    setEngineType(engineType);
  }

  /**
   * Returns the passenger count.
   *
   * @return number of passengers
   */
  public int getPassengerCount() {
    return passengerCount;
  }

  /**
   * Sets the passenger count; values less than 2 are clamped to 2.
   *
   * @param passengerCount new passenger count
   */
  public void setPassengerCount(int passengerCount) {
    this.passengerCount = Math.max(MIN_PASSENGER_COUNT, passengerCount);
  }

  /**
   * Returns the single-letter engine type code.
   *
   * @return engine type character
   */
  public char getEngineType() {
    return engineType;
  }

  /**
   * Sets the engine type if it is a single English letter ({@code a-z} or {@code A-Z}); otherwise
   * uses a default letter.
   *
   * @param engineType new engine type character
   */
  public void setEngineType(char engineType) {
    if (isEnglishLetter(engineType)) {
      this.engineType = engineType;
    } else {
      this.engineType = DEFAULT_ENGINE_TYPE;
    }
  }

  /**
   * Checks whether the given character is an ASCII letter in {@code a-z} or {@code A-Z}.
   *
   * @param ch character to test
   * @return {@code true} if {@code ch} is in {@code a-z} or {@code A-Z}
   */
  private boolean isEnglishLetter(char ch) {
    return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
  }
}
