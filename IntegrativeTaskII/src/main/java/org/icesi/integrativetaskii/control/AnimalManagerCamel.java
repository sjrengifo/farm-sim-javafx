package org.icesi.integrativetaskii.control;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import org.icesi.integrativetaskii.model.Animal;
import org.icesi.integrativetaskii.model.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class AnimalManagerCamel {
    private List<Animal> animals;
    private Runnable increaseScoreCallback;

    public AnimalManagerCamel(Runnable increaseScoreCallback, int[][] mapMatrix, int blockSize) {
        this.increaseScoreCallback = increaseScoreCallback;
        this.animals = new ArrayList<>();
        Random random = new Random();

        // Genera entre 3 y 7 animales en posiciones iniciales válidas
        int numAnimals = random.nextInt(5) + 3;

        for (int i = 0; i < numAnimals; i++) {
            Position position = generateValidPosition(mapMatrix, blockSize); // Una sola generación inicial
            int health = (i % 2 == 0) ? 3 : 5;
            Image animalImage = new Image(getClass().getResourceAsStream("/animation/animals/camel/Camel.png"));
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

    private boolean isValidPosition(Position position, int[][] mapMatrix, int blockSize) {
        int col = (int) (position.getX() / blockSize);
        int row = (int) (position.getY() / blockSize);

        // Verificar si la posición está dentro de los límites del mapa
        if (row < 0 || row >= mapMatrix.length || col < 0 || col >= mapMatrix[0].length) {
            return false;
        }

        // Verificar si no está en un bloque de agua (1)
        return mapMatrix[row][col] != 1;
    }

    private Position generateValidPosition(int[][] mapMatrix, int blockSize) {
        Random random = new Random();
        Position position;

        do {
            int x = random.nextInt(mapMatrix[0].length) * blockSize; // Columna aleatoria
            int y = random.nextInt(mapMatrix.length) * blockSize;    // Fila aleatoria
            position = new Position(x, y);
        } while (!isValidPosition(position, mapMatrix, blockSize));

        return position;
    }

    private Position getNextValidPosition(Position currentPosition, int[][] mapMatrix, int blockSize) {
        Random random = new Random();
        int currentCol = (int) (currentPosition.getX() / blockSize);
        int currentRow = (int) (currentPosition.getY() / blockSize);

        List<Position> validPositions = new ArrayList<>();

        // Buscar vecinos válidos
        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
            for (int colOffset = -1; colOffset <= 1; colOffset++) {
                if (rowOffset == 0 && colOffset == 0) continue;

                int newRow = currentRow + rowOffset;
                int newCol = currentCol + colOffset;

                // Verificar si la posición está dentro del mapa y no es agua
                if (newRow >= 0 && newRow < mapMatrix.length &&
                        newCol >= 0 && newCol < mapMatrix[0].length &&
                        mapMatrix[newRow][newCol] != 1) {
                    validPositions.add(new Position(newCol * blockSize, newRow * blockSize));
                }
            }
        }

        // Elegir una posición válida aleatoriamente
        if (!validPositions.isEmpty()) {
            return validPositions.get(random.nextInt(validPositions.size()));
        }

        // Si no hay posiciones válidas, quedarse en la posición actual
        return currentPosition;
    }

    public void moveAnimals(int[][] mapMatrix, int blockSize) {
        for (Animal animal : animals) {
            Position currentPosition = animal.getPosition();
            Position targetPosition = getNextValidPosition(currentPosition, mapMatrix, blockSize);

            // Movimiento suave hacia la posición objetivo
            double stepSize = 2.0; // Tamaño del paso para movimiento suave
            double deltaX = targetPosition.getX() - currentPosition.getX();
            double deltaY = targetPosition.getY() - currentPosition.getY();

            double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);

            // Normalizar el movimiento para moverse en pasos más pequeños
            if (distance > stepSize) {
                double stepX = (deltaX / distance) * stepSize;
                double stepY = (deltaY / distance) * stepSize;

                // Actualizar la posición del animal gradualmente
                animal.setPosition(new Position(
                        currentPosition.getX() + stepX,
                        currentPosition.getY() + stepY
                ));
            } else {
                // Si el animal ya está cerca de la posición objetivo, simplemente llega allí
                animal.setPosition(targetPosition);
            }
        }
    }


    public List<Animal> getAnimals() {
        return animals;
    }
}
