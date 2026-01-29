package javaapplication8;

public class Car extends Vehicle {
    public Car(String name, int price) {
        super(name, price);
    }

    public boolean isRented() {
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }
}