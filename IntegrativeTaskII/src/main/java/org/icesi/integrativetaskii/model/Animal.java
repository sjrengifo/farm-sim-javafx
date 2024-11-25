package org.icesi.integrativetaskii.model;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.Random;

public class Animal implements Runnable {
    private Position position;
    private int health;
    private Image image;
    private boolean isMoving;
    private int speed;
    private final double detectionRange = 50.0;

    public Animal(Position position, int health, Image image) {
        this.position = position;
        this.health = health;
        this.image = image;
        this.isMoving = true;
        this.speed = 5;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public boolean isMoving() {
        return isMoving;
    }

    public void setMoving(boolean moving) {
        isMoving = moving;
    }

    public double getDetectionRange() {
        return detectionRange;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public boolean isNear(Position playerPosition) {
        double distance = Math.sqrt(
                Math.pow(playerPosition.getX() - position.getX(), 2) +
                        Math.pow(playerPosition.getY() - position.getY(), 2)
        );
        return distance <= detectionRange;
    }

    public void reduceHealth(int amount) {
        health -= amount;
        if (health <= 0) {
            isMoving = false;
        }
    }

    public void draw(GraphicsContext gc) {
        double desiredWidth = 50;
        double desiredHeight = 50;
        gc.drawImage(image, position.getX(), position.getY(), desiredWidth, desiredHeight);
    }

    private void move() {
        Random random = new Random();
        double deltaX = (random.nextBoolean() ? 1 : -1) * speed;
        double deltaY = (random.nextBoolean() ? 1 : -1) * speed;

        position.setX(position.getX() + deltaX);
        position.setY(position.getY() + deltaY);

        if (position.getX() < 0 || position.getX() > 800) { // Ajustar tamaño de mapa
            position.setX(Math.max(0, Math.min(position.getX(), 800)));
        }
        if (position.getY() < 0 || position.getY() > 600) {
            position.setY(Math.max(0, Math.min(position.getY(), 600)));
        }
    }

    @Override
    public void run() {
        while (isMoving) {
            move();
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public int getHealth() {
        return health;
    }
}
