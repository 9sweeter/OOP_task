/*
 * Aggregation: a Car has a Driver, but the driver exists separately.
 */
public class AggregationDemo {

    // A person who drives.
    static class Driver {
        private final String name;

        public Driver(String name) {     // Stores the name when a driver is created.
            this.name = name;
        }

        public String getName() {        // Returns the name.
            return name;
        }
    }

    // A car that can be linked to the driver.
    static class Car {
        private Driver driver;           // Points to a driver made sumwhere. Empty (null) if none.

        public void setDriver(Driver driver) {
            this.driver = driver;        // Links this car to the given driver.
        }

        public void removeDriver() {
            this.driver = null;          // Unlinks the driver. but The driver still exists.
        }

        public void drive() {
            if (driver == null) {
                System.out.println("No driver assigned");
            } else {
                System.out.println(driver.getName() + " is driving the car");
            }
        }
    }

    public static void main(String[] args) {
        Driver driver = new Driver("Susanto");   // A driver that exists on her own.

        Car car1 = new Car();
        Car car2 = new Car();

        car1.setDriver(driver);          // Both cars link to the same driver.
        car2.setDriver(driver);
        car1.drive();
        car2.drive();

        car1.removeDriver();             // Unlink from car1 only.
        car1.drive();                    // car1 now has no driver.

        System.out.println(driver.getName() + " still exists independently");
    }
}