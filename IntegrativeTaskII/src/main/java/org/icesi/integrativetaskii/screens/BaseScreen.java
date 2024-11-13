package org.icesi.integrativetaskii.screens;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import org.icesi.integrativetaskii.model.Achievement;
import org.icesi.integrativetaskii.model.AchievementTree;
import org.icesi.integrativetaskii.model.Item;
import org.icesi.integrativetaskii.model.inventory2;

public abstract class BaseScreen {
    protected Canvas canvas;
    protected GraphicsContext gc;

    protected AchievementTree achievementTree;
    protected boolean isAchievementMenuOpen;
    protected Image grassBlock;
    protected Image waterBlock;
    protected Image rockBlock;
    protected Image secGrass;
    protected Image thrGrass;
    protected inventory2 inventory;
    protected int score;

    public BaseScreen(Canvas canvas) {
        this.canvas = canvas;
        this.isAchievementMenuOpen = false;
        this.gc = canvas.getGraphicsContext2D();
        this.inventory = new inventory2();
        this.achievementTree = new AchievementTree();
        this.score = 0;
        achievementTree.addAchievement(new Achievement("Recoger un objeto del suelo"));
        achievementTree.addAchievement(new Achievement("Plantar el primer cultivo"));
        loadBlockImages();
    }

    private void loadBlockImages() {
        grassBlock = new Image(getClass().getResourceAsStream("/blocks/betterGrass.png"));
        waterBlock = new Image(getClass().getResourceAsStream("/blocks/water.png"));
        rockBlock = new Image(getClass().getResourceAsStream("/blocks/road.png"));
        secGrass = new Image(getClass().getResourceAsStream("/blocks/betterGrass2.png"));
        thrGrass = new Image(getClass().getResourceAsStream("/blocks/betterGrass2.png"));
    }

    // Método para añadir un ítem al inventario
    public void addItemToInventory(Item item) {
        inventory.addItem2(item);
    }

    public abstract void paint();

    public abstract void onKeyPressed(KeyEvent event);

    public abstract void onKeyReleased(KeyEvent event);

    // Método para pintar el inventario en pantalla
    protected void drawInventory() {
        inventory.draw(gc);
    }
}
