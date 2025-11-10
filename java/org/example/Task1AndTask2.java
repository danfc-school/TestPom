package org.example;


public class Task1AndTask2 {
    //Task 1 Leap Year
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        else if (year % 100 == 0){
            return false;
        }
        else if (year % 4 ==0){
            return true;
        }
        else{
            return false;
        }
    }
    //Task 2 Number of Days
    public static int numOfDaysCheck(int year, int month) {
        if (month < 1 || month > 12){
            return 0;
        }
        if (month == 1 || month == 3 || month == 5 ||
            month == 7 || month == 8 || month == 10 || month == 12){
            return 31;
        }
        else if (month == 4 || month == 6 || month == 9 || month ==11){
            return 30;
        }
        else {
            if (isLeapYear(year)) {
                return 29;
            }
            else {
                return 28;
            }
        }

    }

}
