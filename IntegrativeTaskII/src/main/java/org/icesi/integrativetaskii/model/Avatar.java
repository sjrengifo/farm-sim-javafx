package org.icesi.integrativetaskii.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;

import java.util.ArrayList;

public class

Avatar {
    private Canvas canvas;
    private GraphicsContext graphicsContext;
    private Position position;

    // 0 = idle | 1 = run
    private int state;
    private int frame;

    private ArrayList<Image> idles;
    private ArrayList<Image> runs;

    // actions
    private boolean upPressed;
    private boolean down;
    private boolean right;
    private boolean left;

    private boolean canMoveUp = true;
    private boolean canMoveDown = true;
    private boolean canMoveLeft = true;
    private boolean canMoveRight = true;

    private final int[][] mapMatrix;
    private final int blockSize;



    public Avatar(Canvas canvas, int[][] mapMatrix, int blockSize) {
        this.canvas = canvas;
        this.graphicsContext = canvas.getGraphicsContext2D();
        this.position = new Position(100, 450);
        this.idles = new ArrayList<>();
        this.runs = new ArrayList<>();
        this.mapMatrix = mapMatrix; // Referencia a la matriz del mapa
        this.blockSize = blockSize; // Tamaño del bloque

        for (int i = 1; i < 6; i++) {
            Image idle = new Image(getClass().getResourceAsStream("/animation/player/idle/player-idle-" + i + ".png"));
            idles.add(idle);
        }

        for (int i = 1; i < 6; i++) {
            Image run = new Image(getClass().getResourceAsStream("/animation/player/run/player-run-" + i + ".png"));
            runs.add(run);
        }
    }

    public void paint(){
        onMove();
        double scaleFactor = 2.0;

        if(state == 0){
            graphicsContext.drawImage(idles.get(frame%3), position.getX(), position.getY(),
                    idles.get(frame%3).getWidth() * scaleFactor,
                    idles.get(frame%3).getHeight() * scaleFactor);
            frame++;
        }
        else if(state == 1){
            graphicsContext.drawImage(runs.get(frame%5), position.getX(), position.getY(),
                    runs.get(frame%5).getWidth() * scaleFactor,
                    runs.get(frame%5).getHeight() * scaleFactor);
            frame++;
        }
    }

    private boolean isValidMove(double x, double y) {
        // Ajustar las coordenadas del avatar al centro de su bloque
        double adjustedX = x + (idles.get(0).getWidth() * 2) / 2;
        double adjustedY = y + (idles.get(0).getHeight() * 2) / 2;

        // Determinar la columna y fila en la matriz
        int col = (int) (adjustedX / blockSize);
        int row = (int) (adjustedY / blockSize);

        // Verificar límites del mapa
        if (row < 0 || row >= mapMatrix.length || col < 0 || col >= mapMatrix[0].length) {
            return false; // Fuera de los límites
        }

        // Verificar si el bloque es agua
        if (mapMatrix[row][col] == 1) {
            return false; // Bloque de agua
        }

        return true; // Movimiento permitido
    }


    public void setOnKeyPressed(KeyEvent event){
        switch (event.getCode()){
            case UP -> {state = 1; upPressed = true; }
            case DOWN -> {state = 1; down = true;}
            case RIGHT -> {state= 1; right = true;}
            case LEFT -> {state = 1; left = true;}
        }
    }

    public void onKeyReleased(KeyEvent event){
        switch (event.getCode()){
            case UP -> {state= 0; upPressed = false;}
            case DOWN -> {state = 0; down = false;}
            case RIGHT -> {state = 0; right = false;}
            case LEFT -> {state= 0; left = false;}
        }
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }


    public Bounds getCollisionBounds() {
        return new BoundingBox(
                position.getX() - 40 / 2,
                position.getY() - 40 / 2,
                40,
                40
        );
    }

    public void onMove() {
        double nextX = position.getX();
        double nextY = position.getY();

        if (upPressed && canMoveUp) {
            nextY -= 10;
        }
        if (down && canMoveDown) {
            nextY += 10;
        }
        if (right && canMoveRight) {
            nextX += 10;
        }
        if (left && canMoveLeft) {
            nextX -= 10;
        }

        // Validar la posición antes de mover
        if (isValidMove(nextX, nextY)) {
            position.setX(nextX);
            position.setY(nextY);
        } else {
            System.out.println("Movimiento bloqueado: colisión con agua.");
        }
    }


    public Rectangle2D getBounds(){
        return new Rectangle2D(position.getX(), position.getY(), idles.get(0).getWidth(), idles.get(0).getHeight());
    }

    public Rectangle2D getAvatarBounds(){
        Rectangle2D avatarBounds = getBounds();
        double avatarWidth = avatarBounds.getWidth()*0.9;
        double avatarHeigth = avatarBounds.getHeight()*0.9;

        double trunkX = avatarBounds.getMinX() + (avatarBounds.getWidth() - avatarWidth)/2;

        double trunkY = avatarBounds.getMinY() + (avatarBounds.getHeight() - avatarHeigth)/2;
        return new Rectangle2D(trunkX, trunkY, avatarWidth, avatarHeigth);
    }


}
