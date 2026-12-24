package com.campus.shop.model;

public class Customer {
    private final int id;
    private final String name;
    private int points;

    private static int totalCustomers;
    public static final int MAX_POINTS = 1000;

    public Customer(String name, int points) {
        this.id = ++totalCustomers;
        this.name = name;
        addPoints(points);
    }

    public Customer(String name) {
        this(name, 0);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public static int getTotalCustomers() {
        return totalCustomers;
    }

    public void addPoints(int amount) {
        if (amount <= 0) return;
        points += Math.min(amount, MAX_POINTS - points);
    }

    public boolean usePoints(int amount) {
        if (amount <= 0 || amount > points) return false;
        points -= amount;
        return true;
    }

    public String toString() {
        return "C" + id + " " + name + " (" + points + " pts)";
    }
}
