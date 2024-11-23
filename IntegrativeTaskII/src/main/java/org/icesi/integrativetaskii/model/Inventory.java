package org.icesi.integrativetaskii.model;

import org.icesi.integrativetaskii.model.Item;
import org.icesi.integrativetaskii.model.Slot;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Slot> inventorySlots;
    private OnInventoryChangeListener onInventoryChangeListener;

    public Inventory(int numberOfSlots) {
        inventorySlots = new ArrayList<>();
        // Inicializar los slots del inventario
        for (int i = 0; i < numberOfSlots; i++) {
            inventorySlots.add(new Slot());
        }
    }

    public void addItemToInventory(Item item) {
        // Intentar agregar al slot con el mismo ítem
        for (Slot slot : inventorySlots) {
            if (!slot.isEmpty() && slot.getFirstItem().getName().equals(item.getName())) {
                slot.getFirstItem().addQuantity(item.getQuantity()); // Incrementar cantidad
                notifyInventoryChange(slot); // Notificar cambio
                return;
            }
        }

        // Si no se encontró un slot compatible, agregar al primer slot vacío
        for (Slot slot : inventorySlots) {
            if (slot.isEmpty()) {
                slot.addItem(item); // Agregar ítem
                notifyInventoryChange(slot); // Notificar cambio
                return;
            }
        }

        // Si no hay slots disponibles, podrías manejar el caso (opcional)
        System.out.println("El inventario está lleno. No se pudo agregar: " + item.getName());
    }

    private void notifyInventoryChange(Slot slot) {
        if (onInventoryChangeListener != null) {
            onInventoryChangeListener.onInventoryChange(slot);
        }
    }

    public List<Slot> getInventorySlots() {
        return inventorySlots;
    }

    // Registro del listener
    public void setOnInventoryChangeListener(OnInventoryChangeListener listener) {
        this.onInventoryChangeListener = listener;
    }

    // Interfaz para manejar eventos de cambio
    public interface OnInventoryChangeListener {
        void onInventoryChange(Slot slot);
    }
}