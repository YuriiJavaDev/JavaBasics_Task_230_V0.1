package com.yurii.pavlenko;

/**
 * Service for displaying counter information.
 */
public class CounterReporter {
    public void printValue(Counter counter) {
        System.out.println("Current Counter Value: " + counter.currentValue);
    }
}