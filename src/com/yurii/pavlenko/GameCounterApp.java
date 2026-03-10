package com.yurii.pavlenko;

/**
 * Application entry point simulating a game clicker.
 */
public class GameCounterApp {

    public static void main(String[] args) {
        // Initialize our tools and the counter itself
        Counter myCounter = new Counter();
        CounterService service = new CounterService();
        CounterReporter reporter = new CounterReporter();

        System.out.println("[SYSTEM]: Initializing counter...");

        // Simulate "clicking the button" 3 times
        service.increment(myCounter);
        service.increment(myCounter);
        service.increment(myCounter);

        // Display the final result
        reporter.printValue(myCounter);
    }
}