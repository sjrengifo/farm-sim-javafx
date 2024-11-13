package org.icesi.integrativetaskii.control;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import org.icesi.integrativetaskii.model.Animal;
import org.icesi.integrativetaskii.model.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class AnimalManager {
    private List<Animal> animals;
    private final Runnable increaseScoreCallback;

    public AnimalManager(Runnable increaseScoreCallback) {
        this.increaseScoreCallback = increaseScoreCallback;
        this.animals = new ArrayList<>();
        Random random = new Random();

        // Genera entre 3 y 7 animales
        int numAnimals = random.nextInt(5) + 3;

        for (int i = 0; i < numAnimals; i++) {
            Position position = new Position(random.nextInt(800), random.nextInt(600));
            int health = (i % 2 == 0) ? 3 : 5;
            Image animalImage = new Image(getClass().getResourceAsStream("/animation/animals/pig/pig.png"));
            Animal animal = new Animal(position, health, animalImage);
            animals.add(animal);

            // Iniciar el hilo de movimiento
            new Thread(animal).start();
        }
    }

    public void attackNearbyAnimals(Position playerPosition) {
        for (Animal animal : animals) {
            if (animal.isNear(playerPosition)) {
                animal.reduceHealth(1);
                if (animal.getHealth() <= 0) {
                    increaseScoreCallback.run(); // Actualiza el puntaje en InitialScreen
                }
            }
        }
    }

    public void drawAnimals(GraphicsContext gc) {
        animals.removeIf(animal -> animal.getHealth() <= 0);
        for (Animal animal : animals) {
            animal.draw(gc);
        }
    }

    public List<Animal> getAnimals() {
        return animals;
    }
}
