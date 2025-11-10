package org.example;

public class Main {
    static void main() {
        Calculator calculator = new Calculator (3.3, 6.7, '+');
        System.out.println(calculator);
        calculator.setOperator('#');
        System.out.println(calculator);
    }
}

