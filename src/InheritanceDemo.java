/*
 * Inheritance: a Car is af Vehicle,.
 */
public class InheritanceDemo {

    // A general vehicle with a brand and way to start.
    static class Vehicle {
        private final String brand;

        public Vehicle(String brand) {   // Stores da brand when vehicle is created.
            this.brand = brand;
        }

        public String getBrand() {       // Returns the brand.
            return brand;
        }

        public void start() {            // Starts the vehicle the normal way.
            System.out.println(brand + " vehicle starts");
        }
    }

    // A Car is a Vehicle with doors.
    static class Car extends Vehicle {
        private final int doors;

        public Car(String brand, int doors) {
            super(brand);                // Passes the brand up to thw Vehicle.
            this.doors = doors;          // Stores the number of doors.
        }

        public int getDoors() {          // Returns the number of doors.
            return doors;
        }

        // Replaces Vehicle's start() for cars.
        @Override
        public void start() {
            System.out.println(getBrand() + " car: engine ignites");
        }
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota", 4);
        car.start();                     // Uses the Car's start().
        System.out.println("Doors: " + car.getDoors());

        Vehicle vehicle = car;           // A car is a vehicle, so this is allowed.
        vehicle.start();                 // Still uses the Car's start().
    }
}