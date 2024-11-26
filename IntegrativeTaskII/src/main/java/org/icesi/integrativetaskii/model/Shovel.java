package org.icesi.integrativetaskii.model;

import javafx.scene.image.Image;

import java.util.Objects;

public class Shovel extends Item {
    private int durability;

    public Shovel(Position position) {
        super("shovel", new Image(Objects.requireNonNull(Axe.class.getResourceAsStream("/tools/shovel.png"))), 1, position);
        this.durability = 100; // Vida inicial

    }

    public int getDurability() {
        return durability;
    }

    public void decreaseDurability() {
        if (durability > 0) {
            durability -= 10; // Reducir por cada uso
        }
    }

    public boolean isBroken() {
        return durability <= 0;
    }

    @Override
    public void use() {

    }

    public void setDurability(int durability) {
        this.durability = durability;
    }
}
