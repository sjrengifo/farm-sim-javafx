package org.icesi.integrativetaskii.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import java.util.Objects;

public class Tree extends Obstacle {
    private Position position;
    private final double detectionRange = 30.0;
    private int health = 5;
    private Image image;
    private boolean hasSpawnedWood;

    private final double collisionWidth = 10.0;  // Anchura del área de colisión
    private final double collisionHeight = 50.0;


    public Tree(Position position) {
        this.image = new Image(Objects.requireNonNull(Tree.class.getResourceAsStream("/other/tree.png")));
        this.position = position;
        this.hasSpawnedWood = false;

    }

    public boolean hasSpawnedWood() {
        return hasSpawnedWood;
    }

    public void setHasSpawnedWood(boolean hasSpawnedWood) {
        this.hasSpawnedWood = hasSpawnedWood;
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

    public boolean isDead() {
        return health <= 0;
    }

    public Rectangle2D getBounds(){
        return new Rectangle2D(position.getX(), position.getY(), getImage().getWidth(), getImage().getHeight());
    }

    public Rectangle2D getTrunkBounds() {
        Rectangle2D treeBounds = getBounds();
        double trunkWidth = treeBounds.getWidth() * 0.2; // Ancho original
        double trunkHeight = treeBounds.getHeight() * 0.5; // Altura original

        // Ajustar la posición X para que el tronco sea más grande hacia la izquierda
        double trunkX = treeBounds.getMinX() + (treeBounds.getWidth() - trunkWidth) / 2 - (trunkWidth); // Aumentar hacia la izquierda

        double trunkY = treeBounds.getMinY() + (treeBounds.getHeight() - trunkHeight) / 2;
        return new Rectangle2D(trunkX, trunkY, trunkWidth * 0.9, trunkHeight*0.5); // Aumentar el ancho del tronco
    }

}
