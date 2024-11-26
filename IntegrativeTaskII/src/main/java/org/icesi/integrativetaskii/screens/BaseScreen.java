package org.icesi.integrativetaskii.screens;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import org.icesi.integrativetaskii.model.Achievement;
import org.icesi.integrativetaskii.model.AchievementTree;
import org.icesi.integrativetaskii.model.Inventory;
import org.icesi.integrativetaskii.model.Item;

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
    protected Image desertBlock;
    protected Image crespoPlant;
    protected int score;
    protected Inventory inventory;

    public BaseScreen(Canvas canvas) {
        this.canvas = canvas;
        this.isAchievementMenuOpen = false;
        this.gc = canvas.getGraphicsContext2D();


        this.achievementTree = new AchievementTree();
        this.score = 0;
        achievementTree.addAchievement(new Achievement("Recoger hacha del suelo"));
        achievementTree.addAchievement(new Achievement("Plantar el primer cultivo"));
        achievementTree.addAchievement(new Achievement("Cambiar de escenario"));
        loadBlockImages();
    }

    private void loadBlockImages() {
        grassBlock = new Image(getClass().getResourceAsStream("/blocks/betterGrass.png"));
        waterBlock = new Image(getClass().getResourceAsStream("/blocks/water.png"));
        rockBlock = new Image(getClass().getResourceAsStream("/blocks/road.png"));
        secGrass = new Image(getClass().getResourceAsStream("/blocks/betterGrass2.png"));
        thrGrass = new Image(getClass().getResourceAsStream("/blocks/betterGrass2.png"));
        desertBlock = new Image(getClass().getResourceAsStream("/blocks/Desert.png"));
        crespoPlant = new Image(getClass().getResourceAsStream("/plants/crespo.png"));
    }



    public abstract void paint();

    public abstract void onKeyPressed(KeyEvent event);

    public abstract void onKeyReleased(KeyEvent event);

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }


}
