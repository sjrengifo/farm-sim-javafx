package org.icesi.integrativetaskii.model;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class inventory2 {
    private List<Item> items;
    private Item item;

    public inventory2() {
        items = new ArrayList<>();
    }

    public void addItem2(Item item) {
        items.add(item);
    }

    public void removeItem2(Item item) {
        items.remove(item);
    }

    public void draw(GraphicsContext gc) {



        gc.setFont(new Font("Arial", 14));
        int y = 30;
        for (Item item : items) {
            gc.drawImage(item.getIcon(), 20, y, 32, 32); // Icono del ítem
            gc.setFill(Color.WHITE);
            gc.fillText(item.getName() + " x" + item.getQuantity(), 60, y + 20); // Nombre y cantidad
            y += 40;
        }
    }
}
