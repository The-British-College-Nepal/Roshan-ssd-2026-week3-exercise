
package stats;

import java.util.Arrays;

/**
 * Calculates statistical metrics from a collection of integer values.
 *
 * @author Roshan Rokaya
 */
public class Stats {

    private int[] numbers;
    private int count;

    /**
     * Creates a Stats object with the specified capacity.
     *
     * @param capacity maximum number of values that can be stored
     */
    public Stats(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException(
                    "Capacity cannot be negative."
            );
        }

        numbers = new int[capacity];
        count = 0;
    }

    /**
     * Adds an integer value to the collection.
     *
     * @param value the integer value to add
     * @throws IllegalStateException if the array is full
     */
    public void addValue(int value) {
        if (count >= numbers.length) {
            throw new IllegalStateException(
                    "Statistics capacity is full."
            );
        }

        numbers[count] = value;
        count++;
    }

    /**
     * Returns the number of values added.
     *
     * @return the actual number of values stored
     */
    public int getCount() {
        return this.count;
    }

    /**
     * Finds the maximum value.
     *
     * @return the largest value
     * @throws IllegalStateException if no values have been added
     */
    public int getMax() {
        if (count == 0) {
            throw new IllegalStateException(
                    "No values have been added to calculate statistics."
            );
        }

        int max = numbers[0];

        for (int i = 1; i < count; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        return max;
    }

    /**
     * Finds the minimum value.
     *
     * @return the smallest value
     * @throws IllegalStateException if no values have been added
     */
    public int getMin() {
        if (count == 0) {
            throw new IllegalStateException(
                    "No values have been added to calculate statistics."
            );
        }

        int min = numbers[0];

        for (int i = 1; i < count; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        return min;
    }

    /**
     * Calculates the total of all added values.
     *
     * @return the sum of all stored values
     */
    public int getTotal() {
        int total = 0;

        for (int i = 0; i < count; i++) {
            total += numbers[i];
        }

        return total;
    }

    /**
     * Calculates the average of all added values.
     *
     * @return the average as a double
     * @throws IllegalStateException if no values have been added
     */
    public double getAverage() {
        if (count == 0) {
            throw new IllegalStateException(
                    "No values have been added to calculate statistics."
            );
        }

        return getTotal() / (double) count;
    }

    /**
     * Returns the stored values as a string.
     *
     * @return a string representation of the stored values
     */
    @Override
    public String toString() {
        return Arrays.toString(
                Arrays.copyOf(numbers, count)
        );
    }
}
