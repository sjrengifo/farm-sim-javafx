/*
package org.icesi.integrativetaskii.model;

import javafx.scene.image.Image;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Inventory {

    private List<InventorySlot> slots;
    private int maxSlots;

    public Inventory(int maxSlots) {
        this.maxSlots = maxSlots;
        this.slots = new ArrayList<>(maxSlots);
        for (int i = 0; i < maxSlots; i++) {
            slots.add(new InventorySlot(null, 0, false)); // Inicializa los slots vacíos
        }
    }

    public boolean addItem(Image itemImage, int quantity) {
        for (InventorySlot slot : slots) {
            if (slot.getItemImage() != null && slot.getItemImage().equals(itemImage)) {
                slot.setItemCount(slot.getItemCount() + quantity); // Aumenta la cantidad si ya existe el ítem
                return true;
            }
        }
        for (InventorySlot slot : slots) {
            if (slot.getItemImage() == null) {  // Si el slot está vacío, añade el ítem
                slot.setItemImage(itemImage);
                slot.setItemCount(quantity);
                return true;
            }
        }
        return false; // Si no hay espacio
    }

    public InventorySlot getSlot(int index) {
        return slots.get(index);
    }

    public List<InventorySlot> getSlots() {
        return slots;
    }

}
*/
