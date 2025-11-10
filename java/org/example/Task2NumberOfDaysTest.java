package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class Task2NumberOfDaysTest {
    @Test
    public void testFebruaryLeapYear() {
        assertEquals(29, Task1AndTask2.numOfDaysCheck(2024, 2));
    }
    @Test
    public void testFebruaryNotLeapYear() {
        assertEquals(28, Task1AndTask2.numOfDaysCheck(2025, 2));
    }
    @Test
    public void testMonthW31Days(){
        assertEquals(31, Task1AndTask2.numOfDaysCheck(2025, 1));
    }
    @Test
    public void testMonthW30Days() {
        assertEquals(30, Task1AndTask2.numOfDaysCheck(2025, 4));
    }
    @Test
    public void testNullMonth() {
        assertEquals(0, Task1AndTask2.numOfDaysCheck(2025, 0));
    }
}
