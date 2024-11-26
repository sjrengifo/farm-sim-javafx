package org.icesi.integrativetaskii.model;
import javafx.scene.image.ImageView;

import java.util.*;

public class Slot {

    private List<Item> items = new ArrayList<>();
    private final int maxCapacity = 25;
    private Item item;

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    /**
     * Añade un objeto al slot.
     *
     * @param item El objeto a añadir.
     * @return true si el objeto fue añadido, false si el slot está lleno.
     */
    public boolean addItem(Item item) {
        if (items.size() < maxCapacity) {
            items.add(item);
            return true;
        }
        this.item = item;
        return false;
    }

    /**
     * Elimina un objeto del slot.
     *
     * @param item El objeto a eliminar.
     * @return true si el objeto fue eliminado, false si no estaba en el slot.
     */
    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    /**
     * Devuelve la lista de objetos en el slot.
     *
     * @return Lista de objetos.
     */
    public List<Item> getItems() {
        return items;
    }

    /**
     * Devuelve el número de objetos en el slot.
     *
     * @return Cantidad de objetos en el slot.
     */
    public int getItemCount() {
        return items.size();
    }

    /**
     * Devuelve si el slot está lleno.
     *
     * @return true si el slot está lleno, false en caso contrario.
     */
    public boolean isFull() {
        return items.size() >= maxCapacity;
    }

    /**
     * Devuelve si el slot está vacío.
     *
     * @return true si el slot está vacío, false en caso contrario.
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Limpia todos los objetos del slot.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Devuelve el primer objeto del slot.
     *
     * @return El primer objeto, o null si el slot está vacío.
     */
    public Item getFirstItem() {
        return items.isEmpty() ? null : items.get(0);
    }

    /**
     * Devuelve cuántas posiciones quedan disponibles en el slot.
     *
     * @return Número de espacios disponibles.
     */
    public int getAvailableSpace() {
        return maxCapacity - items.size();
    }


}