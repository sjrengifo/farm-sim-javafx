package org.icesi.integrativetaskii.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public abstract class Item {

    private String name;         // Nombre del ítem
    private Image icon;          // Icono o imagen que representa al ítem
    private int quantity;        // Cantidad de este ítem en el inventario
    private Position position;
    private int durability;

    // Constructor
    public Item(String name, Image icon, int quantity, Position position) {
        this.name = name;
        this.icon = icon;
        this.quantity = quantity;
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    // Getters y setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Image getIcon() {
        return icon;
    }

    public void setIcon(Image icon) {
        this.icon = icon;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Métodos para incrementar y reducir cantidad
    public void addQuantity(int amount) {
        this.quantity += amount;
    }

    public void reduceQuantity(int amount) {
        this.quantity = Math.max(0, this.quantity - amount); // Evita cantidades negativas
    }

    // Método abstracto para usar el ítem, que debe implementarse en subclases
    public abstract void use();


    public Bounds getCollisionBounds() {
        return new BoundingBox(position.getX(), position.getY(), getIcon().getWidth(), getIcon().getHeight());
    }

    public int getDurability() {
        return durability;
    }

    public void setDurability(int durability) {
        this.durability = durability;
    }
}
