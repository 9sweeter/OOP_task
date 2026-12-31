/*
 * Composition: a Car builds its own Engine,  the engine belongs only to the car.
 */
public class CompositionDemo {

    // An engine with horsepower value.
    static class Engine {
        private final int horsepower;

        public Engine(int horsepower) {  // Stores the horsepower when an engine is created.
            this.horsepower = horsepower;
        }

        public void run() {              // Prints a message that the engine is running.
            System.out.println("Engine (" + horsepower + " hp) is running");
        }
    }

    // A car that owns one engine.
    static class Car {
        private final Engine engine;     // Only the car can use this engine. Its never replaced.

        public Car(int horsepower) {
            this.engine = new Engine(horsepower);   // The car creates its own engine.
        }

        public void drive() {
            engine.run();                // Asks the engine to run.
            System.out.println("Car is driving");
        }
    }

    public static void main(String[] args) {
        Car car = new Car(150);          // Also creates a 150 hp engine inside the car.
        car.drive();
    }
}