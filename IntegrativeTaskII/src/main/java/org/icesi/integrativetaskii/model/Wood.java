package org.icesi.integrativetaskii.model;

import javafx.scene.image.Image;

import java.util.Objects;

public class Wood extends Item{
    // En la clase Wood
    private boolean isInteractable = false;

    public Wood(Position position) {
        super("wood", new Image(Objects.requireNonNull(Axe.class.getResourceAsStream("/other/wood.png"))), 1, position);
    }

    public void setInteractable(boolean interactable) {
        this.isInteractable = interactable;
    }

    public boolean isInteractable() {
        return isInteractable;
    }

    @Override
    public void use() {

    }
}