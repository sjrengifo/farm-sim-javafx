package org.icesi.integrativetaskii.model;

import javafx.scene.image.Image;

import java.util.Objects;

public class CactusFruit extends Item{

    private boolean isInteractable = false;

    public CactusFruit(Position position) {
        super("CactusFruit", new Image(Objects.requireNonNull(Axe.class.getResourceAsStream("/other/CactusFruit.png"))), 1, position);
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
