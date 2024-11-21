package org.icesi.integrativetaskii.screens;

import javafx.geometry.Bounds;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import org.icesi.integrativetaskii.model.*;

import java.util.ArrayList;
import java.util.List;

public class SecondScreen extends BaseScreen {

    private final int[][] mapMatrix;
    private Avatar avatar;
    private Image tree;
    private Tree[] trees;
    private List<Item> itemsOnScreen;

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


        this.trees = new Tree[] {
                new Tree(new Position(400, 300)),
                new Tree(new Position(100, 133)),
                new Tree(new Position(50, 250))

        };

        this.avatar = new Avatar(canvas);

        avatar.setPosition(new Position(5, 525));
    }

    @Override
    public void paint() {
        mapCollitions();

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

        avatar.paint();
        for (Tree tree : trees) {
            gc.drawImage(tree.getImage(), tree.getPosition().getX(), tree.getPosition().getY(), 125, 125);
            checkCollisions(tree);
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

    @Override
    public void onKeyPressed(KeyEvent event) {
        avatar.setOnKeyPressed(event);
    }

    @Override
    public void onKeyReleased(KeyEvent event) {
        avatar.onKeyReleased(event);
    }

    public void checkItemCollisions() {
        if (avatar == null || itemsOnScreen == null || inventory == null) {
            System.err.println("Referencia nula detectada en checkItemCollisions");

            return;
        }

        Bounds avatarBounds = avatar.getCollisionBounds();
        for (Item item : new ArrayList<>(itemsOnScreen)) {
            if (item != null && avatarBounds.intersects(item.getCollisionBounds())) {
                inventory.addItemToInventory(item);
                itemsOnScreen.remove(item);
                break;
            }
        }
    }

    private void checkCollisions(Tree tree) {
        Rectangle2D avatarBounds = avatar.getAvatarBounds();
        Rectangle2D treeBounds = tree.getTrunkBounds();



        if (avatarBounds.intersects(treeBounds)) {

            // Bloquear movimiento si deseas que el Avatar no atraviese el árbol
            if (avatarBounds.getMinY() < treeBounds.getMinY()) {
                avatar.setPosition(new Position(avatar.getPosition().getX(), avatar.getPosition().getY()-10));

            } else if (avatarBounds.getMaxY() > treeBounds.getMaxY()) {
                avatar.setPosition(new Position(avatar.getPosition().getX(), avatar.getPosition().getY()+10));

            } else if (avatarBounds.getMinX() < treeBounds.getMinX()) {
                avatar.setPosition(new Position(avatar.getPosition().getX()-10, avatar.getPosition().getY()));

            } else if (avatarBounds.getMaxX() > treeBounds.getMaxX()) {
                avatar.setPosition(new Position(avatar.getPosition().getX()+10, avatar.getPosition().getY()));

            }
        }
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    private void mapCollitions() {
        double avatarWidth = avatar.getBounds().getWidth(); // Ancho del avatar
        double avatarHeight = avatar.getBounds().getHeight(); // Alto del avatar

        double x = avatar.getPosition().getX();
        double y = avatar.getPosition().getY();

        // Asegurarse de que el avatar permanezca dentro de los límites del canvas
        if (x < 0) {
            x = 0;
        }
        if (y < 0) {
            y = 0;
        }
        if (x + avatarWidth > canvas.getWidth()) {
            x = canvas.getWidth() - avatarWidth - 10;
        }
        if (y + avatarHeight > canvas.getHeight()) {
            y = canvas.getHeight() - avatarHeight - 10;
        }

        // Actualizar la posición del avatar
        avatar.setPosition(new Position(x, y));
    }
}
