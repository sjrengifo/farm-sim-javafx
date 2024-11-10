package org.icesi.integrativetaskii.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.image.Image;

import java.util.Objects;

public class Tree extends Obstacle {
    private Position position;
    private final double detectionRange = 30.0;
    private int health = 5;
    private Image image;

    private final double collisionWidth = 40.0;  // Anchura del área de colisión
    private final double collisionHeight = 40.0;

    public Tree(Position position) {
        this.image = new Image(Objects.requireNonNull(Tree.class.getResourceAsStream("/other/tree.png")));
        this.position = position;
    }

    public boolean isNear(Position playerPosition) {
        double distance = Math.sqrt(
                Math.pow(playerPosition.getX() - position.getX(), 2) +
                        Math.pow(playerPosition.getY() - position.getY(), 2)
        );
        return distance <= detectionRange;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public double getDetectionRange() {
        return detectionRange;
    }

    public int getHealth() {
        return health;
    }


    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void decreaseHealth() {
        if (health > 0) {
            setHealth(health-1);
        }
    }

    public boolean isDestroyed() {
        return health <= 0;
    }

    public Bounds getCollisionBounds() {
        return new BoundingBox(
                position.getX() - collisionWidth / 2,
                position.getY() - collisionHeight / 2,
                collisionWidth,
                collisionHeight
        );
    }
}
