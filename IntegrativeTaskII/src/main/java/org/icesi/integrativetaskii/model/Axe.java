package org.icesi.integrativetaskii.model;

import javafx.scene.image.Image;

import java.util.Objects;

public class Axe extends Item{
    public Axe(Position position) {
        super("axe", new Image(Objects.requireNonNull(Axe.class.getResourceAsStream("/tools/axe.png"))), 1, position);

    }

    @Override
    public void use() {

    }

    @Override
    public String getDescription() {
        return "";
    }
}
