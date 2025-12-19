package com.calculator;

import java.io.BufferedReader;
import java.io.Console;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        Calculator calculator = new Calculator();
        System.out.println("Enter First Number: ");
        double firstValue = Double.parseDouble(reader.readLine());
        System.out.println("Enter operation: ");
        String operation = reader.readLine();
        System.out.println("Enter Second Number: ");
        double secondValue = Double.parseDouble(reader.readLine());


        switch (operation) {
            case "+": calculator.add(firstValue, secondValue);
            break;
            case "-": calculator.subtact(firstValue, secondValue);
            break;
            case "*": calculator.multiply(firstValue, secondValue);
            break;
            case "/": calculator.divide(firstValue, secondValue);
        }

        System.out.println(calculator.getTotal());
    }
}
