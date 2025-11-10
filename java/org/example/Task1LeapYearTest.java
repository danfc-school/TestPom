package org.example;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class Task1LeapYearTest {
    @Test
    public void testLeapYearDivisibleBy4(){
        assertTrue(Task1AndTask2.isLeapYear(2020));
    }
    @Test
    public void testLeapYearNotDivisibleBy100() {
        assertFalse(Task1AndTask2.isLeapYear(2000));
    }
    @Test
    public void testLeapYearDivisibleBy400() {
        assertTrue(Task1AndTask2.isLeapYear(2000));
    }
    @Test
    public void testNotLeapYear() {
        assertFalse(Task1AndTask2.isLeapYear(2025));
    }
}
