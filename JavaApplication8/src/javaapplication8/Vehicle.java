
package javaapplication8;

public abstract class Vehicle implements Rentable {
    protected String name;
    protected int price;
    protected boolean rented;

    public Vehicle(String name, int price) {
        this.name = name;
        this.price = price;
        this.rented = false;
    }

    @Override
    public boolean isAvailable() {
        return !rented;
    }

    @Override
    public void setAvailable(boolean available) {
        this.rented = !available;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}