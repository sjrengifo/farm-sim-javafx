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



    public Avatar(Canvas canvas){
        this.canvas = canvas;
        this.graphicsContext = canvas.getGraphicsContext2D();
        position = new Position(100, 450);
        idles = new ArrayList<>();
        runs = new ArrayList<>();


        for (int i = 1; i < 6; i++) {
            Image idle = new Image(getClass().getResourceAsStream("/animation/player/idle/player-idle-"+i+".png"));
            idles.add(idle);
        }

        for (int i = 1; i < 6; i++) {
            Image run = new Image(getClass().getResourceAsStream("/animation/player/run/player-run-"+i+".png"));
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
        if (upPressed && canMoveUp) {
            position.setY(position.getY() - 10);
        }
        if (down && canMoveDown) {
            position.setY(position.getY() + 10);
        }
        if (right && canMoveRight) {
            position.setX(position.getX() + 10);
        }
        if (left && canMoveLeft) {
            position.setX(position.getX() - 10);
        }
    }

    public void blockMovement(String direction) {
        switch (direction) {
            case "UP":
                canMoveUp = false;
                break;
            case "DOWN":
                canMoveDown = false;
                break;
            case "LEFT":
                canMoveLeft = false;
                break;
            case "RIGHT":
                canMoveRight = false;
                break;
        }
    }

    public void allowMovement() {
         canMoveUp = true;
         canMoveDown = true;
         canMoveLeft = true;
         canMoveRight = true;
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
