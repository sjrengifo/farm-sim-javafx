package org.icesi.integrativetaskii.model;

import javafx.scene.image.Image;

import java.util.Objects;

public class wood extends Item{

    public wood(Position position) {
        super("wood", new Image(Objects.requireNonNull(Axe.class.getResourceAsStream("/other/wood.png"))), 1, position);
    }

    @Override
    public void use() {

    }

    @Override
    public String getDescription() {
        return "";
    }
}
