package org.icesi.integrativetaskii.screens;

import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.icesi.integrativetaskii.control.AnimalManager;
import org.icesi.integrativetaskii.control.StardewValleyMainController;
import org.icesi.integrativetaskii.model.Avatar;

public class InitialScreen extends BaseScreen {

    private final int[][] mapMatrix;
    private Avatar avatar;
    private Image portalImage;
    private int portalX = 5;
    private int portalY = 5;
    private AnimalManager animalManager;
    private Image scareCrow;
    private Image tree;

    public InitialScreen(Canvas canvas) {
        super(canvas);

        this.mapMatrix = new int[][]{
                {1, 1, 1, 1, 1, 1, 0, 0, 2, 2, 2, 0, 0},
                {0, 1, 1, 1, 1, 0, 3, 2, 2, 2, 0, 3, 0},
                {0, 4, 1, 1, 0, 4, 2, 2, 2, 0, 0, 0, 4},
                {0, 0, 4, 3, 4, 2, 2, 2, 0, 3, 0, 3, 0},
                {0, 3, 0, 3, 2, 2, 2, 0, 4, 4, 3, 0, 0},
                {4, 0, 0, 2, 2, 2, 4, 0, 0, 0, 0, 3, 0},
                {0, 4, 2, 2, 2, 0, 3, 0, 3, 0, 4, 0, 1},
                {0, 2, 2, 2, 3, 0, 4, 0, 3, 0, 0, 1, 1},
                {2, 2, 2, 0, 3, 0, 4, 4, 0, 0, 1, 1, 1},
                {2, 2, 4, 0, 4, 0, 0, 0, 0, 1, 1, 1, 1}
        };

        // Initialize the avatar
        this.avatar = new Avatar(canvas);
        this.portalImage = new Image(getClass().getResourceAsStream("/other/portal.gif"));
        this.scareCrow = new Image(getClass().getResourceAsStream("/other/scareCrow.png"));
        this.tree = new Image(getClass().getResourceAsStream("/other/tree.png"));
        this.animalManager = new AnimalManager();
    }

    @Override
    public void paint() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Render the map
        int blockSize = 64;
        for (int row = 0; row < mapMatrix.length; row++) {
            for (int col = 0; col < mapMatrix[row].length; col++) {
                Image blockImage = getBlockImage(mapMatrix[row][col]);
                if (blockImage != null) {
                    gc.drawImage(blockImage, col * blockSize, row * blockSize, blockSize, blockSize);
                }
            }
        }
        gc.drawImage(portalImage, portalX * blockSize, portalY * blockSize, blockSize, blockSize);
        gc.drawImage(scareCrow, 600,200, 125, 125);
        gc.drawImage(tree, 100,133, 125, 125);
        gc.drawImage(tree, 30,200, 125, 125);
        gc.drawImage(tree, 400,300, 125, 125);

        avatar.paint();
        animalManager.drawAnimals(gc);
        if (isAvatarOnPortal()) {
            StardewValleyMainController.SCREEN = 1;
        }
    }

    private Image getBlockImage(int blockType) {
        return switch (blockType) {
            case 0 -> grassBlock;
            case 1 -> waterBlock;
            case 2 -> rockBlock;
            case 3 -> secGrass;
            case 4 -> thrGrass;
            default -> null;
        };
    }

    private boolean isAvatarOnPortal() {
        int blockSize = 64;
        double avatarX = avatar.getPosition().getX();
        double avatarY = avatar.getPosition().getY();
        return (avatarX >= portalX * blockSize && avatarX < (portalX + 1) * blockSize) &&
                (avatarY >= portalY * blockSize && avatarY < (portalY + 1) * blockSize);
    }

    @Override
    public void onKeyPressed(KeyEvent event) {
        avatar.setOnKeyPressed(event);
        if (event.getCode() == KeyCode.X) {
            animalManager.attackNearbyAnimals(avatar.getPosition());
        }
    }

    @Override
    public void onKeyReleased(KeyEvent event) {
        avatar.onKeyReleased(event);
    }
}
