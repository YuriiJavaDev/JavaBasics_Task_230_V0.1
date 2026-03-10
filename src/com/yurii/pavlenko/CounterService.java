package com.yurii.pavlenko;

/**
 * Handles the logic of modifying the counter.
 */
public class CounterService {

    /**
     * Increases the counter's value by 1.
     */
    public void increment(Counter counter) {
        counter.currentValue++;
    }
}