package org.icesi.integrativetaskii.screens;

import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import org.icesi.integrativetaskii.model.Avatar;
import org.icesi.integrativetaskii.model.Position;

public class SecondScreen extends BaseScreen {

    private final int[][] mapMatrix;
    private Avatar avatar;
    private Image tree;

    public SecondScreen(Canvas canvas) {
        super(canvas);

        this.mapMatrix = new int[][]{
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2},
                {0, 3, 0, 0, 0, 0, 0, 0, 0, 3, 3, 4, 0},
                {0, 3, 0, 4, 0, 0, 3, 0, 0, 4, 0, 0, 0},
                {0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 4, 4, 0, 4, 0, 3, 0, 0, 4, 0}
        };


        this.avatar = new Avatar(canvas);
        this.tree = new Image(getClass().getResourceAsStream("/other/tree.png"));
        avatar.setPosition(new Position(5, 525));
    }

    @Override
    public void paint() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        Image caucaImage = new Image(getClass().getResourceAsStream("/background/cauca.png"));
        double canvasWidth = canvas.getWidth();
        double halfHeight = 350;

        gc.drawImage(caucaImage, 0, 0, canvasWidth, halfHeight);

        int blockSize = 64;
        int startRow = (int) (halfHeight / blockSize);

        for (int row = startRow; row < mapMatrix.length; row++) {
            for (int col = 0; col < mapMatrix[row].length; col++) {
                Image blockImage = getBlockImage(mapMatrix[row][col]);
                if (blockImage != null) {
                    gc.drawImage(blockImage, col * blockSize, row * blockSize, blockSize, blockSize);
                }
            }
        }


        gc.drawImage(tree, 300,400, 125, 125);
        gc.drawImage(tree, 700,300, 125, 125);
        drawInventory();
        avatar.paint();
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

    @Override
    public void onKeyPressed(KeyEvent event) {
        avatar.setOnKeyPressed(event);
    }

    @Override
    public void onKeyReleased(KeyEvent event) {
        avatar.onKeyReleased(event);
    }
}
