package org.icesi.integrativetaskii.model;
import java.util.*;

public class Slot {

    private List<Item> items = new ArrayList<>();
    private final int maxCapacity = 25;

    public boolean addItem(Item item) {
        if (items.size() < maxCapacity) {
            items.add(item);
            return true;
        }
        return false;
    }

    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    // Getters y otros métodos si los necesitas
}