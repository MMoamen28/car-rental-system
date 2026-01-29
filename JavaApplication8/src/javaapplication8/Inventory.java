
package javaapplication8;

import java.util.ArrayList;
import java.util.List;

public class Inventory<T extends Rentable> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public void removeItem(T item) {
        items.remove(item);
    }

    public List<T> getItems() {
        return items;
    }
}
