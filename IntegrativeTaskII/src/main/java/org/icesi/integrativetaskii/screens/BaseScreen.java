package org.icesi.integrativetaskii.screens;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;

public abstract class BaseScreen {
    protected Canvas canvas;
    protected GraphicsContext gc;

    protected Image grassBlock;
    protected Image waterBlock;
    protected Image rockBlock;

    public BaseScreen(Canvas canvas) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();

        loadBlockImages();
    }

    private void loadBlockImages() {
        grassBlock = new Image(getClass().getResourceAsStream("/blocks/grass.png"));
        waterBlock = new Image(getClass().getResourceAsStream("/blocks/water.png"));
        rockBlock = new Image(getClass().getResourceAsStream("/blocks/ground.png"));
    }

    public abstract void paint();

    public abstract void onKeyPressed(KeyEvent event);

    public abstract void onKeyReleased(KeyEvent event);
}
