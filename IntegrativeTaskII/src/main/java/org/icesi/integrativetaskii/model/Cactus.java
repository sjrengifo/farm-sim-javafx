package org.icesi.integrativetaskii.model;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import java.util.Objects;

public class Cactus  extends Obstacle{
    private Position position;
    private final double detectionRange = 30.0;
    private int health = 5;
    private Image image;
    private boolean hasSpawnedCactusFruit;

    private final double collisionWidth = 10.0;  // Anchura del área de colisión
    private final double collisionHeight = 50.0;


    public Cactus(Position position) {
        this.image = new Image(Objects.requireNonNull(Tree.class.getResourceAsStream("/other/Cactus.png")));
        this.position = position;
        this.hasSpawnedCactusFruit = false;

    }

    public boolean hasSpawnedCactusFruit() {
        return hasSpawnedCactusFruit;
    }

    public void setHasSpawnedCactusFruit(boolean hasSpawnedCactusFruit) {
        this.hasSpawnedCactusFruit = hasSpawnedCactusFruit;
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
        Rectangle2D cactusBounds = getBounds();
        double trunkWidth = cactusBounds.getWidth() * 0.10; // Ancho original
        double trunkHeight = cactusBounds.getHeight() * 0.4; // Altura original

        // Ajustar la posición X y Y para mover el tronco más hacia arriba y a la izquierda
        double trunkX = cactusBounds.getMinX() + (cactusBounds.getWidth() - trunkWidth) / 2 - 140; // Mueve 10 px hacia la izquierda
        double trunkY = cactusBounds.getMinY() + (cactusBounds.getHeight() - trunkHeight) / 2 - 70; // Mueve 10 px hacia arriba

        return new Rectangle2D(trunkX, trunkY, trunkWidth * 0.9, trunkHeight * 0.5); // Aumentar el ancho del tronco si es necesario
    }
}
