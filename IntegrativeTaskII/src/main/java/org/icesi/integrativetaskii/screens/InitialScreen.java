package org.icesi.integrativetaskii.screens;

import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import org.icesi.integrativetaskii.model.Avatar;

public class InitialScreen extends BaseScreen {

    private final int[][] mapMatrix;
    private Avatar avatar;

    public InitialScreen(Canvas canvas) {
        super(canvas);

        this.mapMatrix = new int[][]{
                {1, 1, 1, 1, 1, 1, 0, 0, 2, 2, 2, 0, 0},
                {0, 1, 1, 1, 1, 0, 0, 2, 2, 2, 0, 0, 0},
                {0, 0, 1, 1, 0, 0, 2, 2, 2, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 1},
                {0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 1, 1},
                {2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1},
                {2, 2, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}
        };

        // Initialize the avatar
        this.avatar = new Avatar(canvas);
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

        avatar.paint();
    }

    private Image getBlockImage(int blockType) {
        return switch (blockType) {
            case 0 -> grassBlock;
            case 1 -> waterBlock;
            case 2 -> rockBlock;
            default -> null;
        };
    }

    @Override
    public void onKeyPressed(KeyEvent event) {
        avatar.setOnKeyPressed(event);
    }

    @Override
    public void onKeyReleased(KeyEvent event) {
        avatar.onKeyReleased(event);
    }
}
