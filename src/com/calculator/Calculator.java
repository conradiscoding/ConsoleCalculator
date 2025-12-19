package com.calculator;

public class Calculator {
    private double a;
    private double b;
    private double total;
    public Calculator() {
    }
    public Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }
    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void add(double a, double b) {
        total = a + b;
    }

    public void subtact(double a, double b) {
        total = a - b;
    }

    public void multiply(double a, double b) {
        total = a * b;
    }
    public void divide(double a, double b) {
        total = a / b;
    }

}
