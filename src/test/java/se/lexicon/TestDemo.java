package se.lexicon;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestDemo {

    @DisplayName("Find the maximum and minimum number with positive value")
    @Test
    void findMaxAndMinWithPositiveValue(){

        int[] num ={5, 29, 86, 60};

        int actualMax = FindMaxAndMin.maxNumber(num);
        int actualMin = FindMaxAndMin.minNumber(num);


        int expectedMax = 86;
        int expectedMin = 5;

        assertEquals(expectedMax, actualMax, "The maximum should be 86");
        assertEquals(expectedMin, actualMin, "Should be 5");
    }

    @DisplayName("Find the maximum number with negative numbers")
    @Test
    void findMaxNumberWithNegativeNumbers() {

        int[] num = {-2, -5, -3, -1};

        int actualMax = FindMaxAndMin.maxNumber(num);
        int actualMin = FindMaxAndMin.minNumber(num);


        int expectedMax = -1;
        int expectedMin = -5;

        assertEquals(expectedMax, actualMax, "should be -1");
        assertEquals(expectedMin, actualMin, "Should be -5");
    }

    @Test
    void findMaxNumberWithMixedValue (){
        int[] numbers = {-1, 5, 3, -9, 2};
        int expectedMax = 5;
        int expectedMin = -9;
        int actualMax = FindMaxAndMin.maxNumber(numbers);
        int actualMin = FindMaxAndMin.minNumber(numbers);

        assertEquals(expectedMax, actualMax, "Should be 5");
        assertEquals(expectedMin, actualMin, "Should be -9");

    }

    @Test
    void findMaxNumberWithEmptyArray() {
        int[] numbers = {};
        assertThrows(IllegalArgumentException.class, () -> FindMaxAndMin.maxNumber(numbers), "Should throw IllegalArgumentException for empty array");
        assertThrows(IllegalArgumentException.class, () -> FindMaxAndMin.minNumber(numbers), "Should throw IllegalArgumentException for empty array");

    }

}
