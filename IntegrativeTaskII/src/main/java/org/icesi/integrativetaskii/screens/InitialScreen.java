package org.icesi.integrativetaskii.screens;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import org.icesi.integrativetaskii.control.AnimalManager;
import org.icesi.integrativetaskii.control.StardewValleyMainController;
import org.icesi.integrativetaskii.model.*;

import java.util.List;

public class InitialScreen extends BaseScreen {

    private final int[][] mapMatrix;
    private Avatar avatar;
    private Image portalImage;
    private int portalX = 5;
    private int portalY = 5;
    private AnimalManager animalManager;
    private Image scareCrow;
    private Image tree;
    private Axe axe;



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

        this.animalManager = new AnimalManager(this::increaseScore);

        Position axePosition = new Position(400,450);

        this.axe = new Axe(axePosition);
        StackPane root = new StackPane();

    }

    @Override
    public void paint() {

        checkCollisions();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        Position treePosition = new Position(100, 133);
        Position treePosition1 = new Position(30, 200);
        Position treePosition2 = new Position(400, 300);

        Tree tree = new Tree(treePosition);
        Tree tree1 = new Tree(treePosition1);
        Tree tree2 = new Tree(treePosition2);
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
        gc.drawImage(tree.getImage(), tree.getPosition().getX(), tree.getPosition().getY(),125,125);
        gc.drawImage(tree1.getImage(), tree1.getPosition().getX(), tree1.getPosition().getY(),125,125);
        gc.drawImage(tree2.getImage(), tree2.getPosition().getX(), tree2.getPosition().getY(),125,125);

        if(axe != null) {
            gc.drawImage(axe.getIcon(), axe.getPosition().getX(), axe.getPosition().getY(), 45, 45);
        }
        avatar.paint();
        animalManager.drawAnimals(gc);
        drawInventory();

        if (isAvatarOnPortal()) {
            StardewValleyMainController.SCREEN = 1;
        }

        gc.setFill(Color.WHITE);
        gc.setFont(new Font("Arial", 20));
        gc.fillText("Score: " + score, 715, 30);

        updateAx();
        if (isAchievementMenuOpen) {
            achievementTree.paint(gc, 100, 100);  // Dibuja el árbol de logros en el canvas
        }
    }
    public void updateAx() {
        // Verifica si el jugador está cerca del hacha (colisión simple)
        if (axe != null &&
                Math.abs(avatar.getPosition().getX() - axe.getPosition().getX()) < 32 &&
                Math.abs(avatar.getPosition().getY() - axe.getPosition().getY()) < 32) {

            inventory.addItem2(axe); // Añade el hacha al inventario
            axe = null; // Elimina el hacha de la pantalla después de recogerla
            completeAchievement("Recoger un objeto del suelo");

        }
    }

    public void checkCollisions() {
        Tree[] trees = {
                new Tree(new Position(100, 133)),
                new Tree(new Position(30, 200)),
                new Tree(new Position(400, 300))
        };

        for (Tree tree : trees) {
            if (tree.isNear(avatar.getPosition())) {
                double deltaX = avatar.getPosition().getX() - tree.getPosition().getX();
                double deltaY = avatar.getPosition().getY() - tree.getPosition().getY();

                // Calculamos en qué dirección ajustar al avatar
                if (Math.abs(deltaX) > Math.abs(deltaY)) {
                    // Ajuste horizontal
                    if (deltaX > 0) {
                        // Mueve el avatar hacia la derecha
                        avatar.setPosition(new Position(tree.getPosition().getX() + tree.getDetectionRange(), avatar.getPosition().getY()));
                    } else {
                        // Mueve el avatar hacia la izquierda
                        avatar.setPosition(new Position(tree.getPosition().getX() - tree.getDetectionRange(), avatar.getPosition().getY()));
                    }
                } else {
                    // Ajuste vertical
                    if (deltaY > 0) {
                        // Mueve el avatar hacia abajo
                        avatar.setPosition(new Position(avatar.getPosition().getX(), tree.getPosition().getY() + tree.getDetectionRange()));
                    } else {
                        // Mueve el avatar hacia arriba
                        avatar.setPosition(new Position(avatar.getPosition().getX(), tree.getPosition().getY() - tree.getDetectionRange()));
                    }
                }
            }
        }
    }
    /*
    private void drawInventory() {
        // Posición y tamaño del inventario
        double inventoryX = canvas.getWidth() - 200;
        double inventoryY = canvas.getHeight() - 100;
        double inventoryWidth = 180;
        double inventoryHeight = 80;

        // Dibuja el rectángulo del inventario con bordes redondeados
        gc.setFill(Color.DARKGRAY);
        gc.fillRoundRect(inventoryX, inventoryY, inventoryWidth, inventoryHeight, 15, 15);

        // Dibuja cada ítem en el inventario
        double slotSize = 30;
        double slotPadding = 10;
        double xOffset = inventoryX + 10;
        double yOffset = inventoryY + 10;

        // Usa getSlots() para acceder a los elementos
        List<InventorySlot> slots = inventory.getSlots();  // Cambié de java.awt.List a java.util.List
        for (int i = 0; i < slots.size(); i++) {
            InventorySlot slot = slots.get(i);  // Cambié esto de inventory.get(i)
            if (slot != null) {
                Image itemImage = slot.getItemImage();
                int itemCount = slot.getItemCount();

                // Dibuja la imagen del ítem
                gc.drawImage(itemImage, xOffset, yOffset, slotSize, slotSize);

                // Dibuja el contador de cantidad del ítem
                gc.setFill(Color.WHITE);
                gc.fillText(String.valueOf(itemCount), xOffset + slotSize - 10, yOffset + slotSize - 5);

                xOffset += slotSize + slotPadding;
            }
        }
    }

    public void addItemToInventory(Image itemImage) {
        // Cargar la imagen del ítem que quieres agregar al inventario
        // Image itemImage = new Image(getClass().getResourceAsStream("/other/scareCrow.png"));
        boolean success = inventory.addItem(itemImage, 1);
        // Verificar si el ítem se ha agregado correctamente
        if (success) {
            System.out.println("Ítem agregado al inventario");
        } else {
            System.out.println("No se pudo agregar el ítem, inventario lleno");
        }
    }

    private boolean isAvatarOnAxe() {
        // El tamaño del hacha en la pantalla
        double axeX = 200;
        double axeY = 500;
        double axeWidth = 45;
        double axeHeight = 45;

        // Obtener las coordenadas del avatar
        double avatarX = avatar.getPosition().getX();
        double avatarY = avatar.getPosition().getY();

        // Comprobar si el avatar está dentro de las coordenadas del hacha
        return (avatarX >= axeX && avatarX < axeX + axeWidth) &&
                (avatarY >= axeY && avatarY < axeY + axeHeight);
    }


     */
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
        int blockSize = 34;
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
        if (event.getCode() == KeyCode.L) {
            isAchievementMenuOpen = true;
            System.out.println("Mostrando logros");
        }
    }

    public void increaseScore() {
        score++;
    }

    public void completeAchievement(String achievementName) {
        AchievementNode node = findAchievement(achievementTree.getRoot(), achievementName);
        if (node != null) {
            node.getAchievement().complete();
        }
    }

    private AchievementNode findAchievement(AchievementNode node, String achievementName) {
        if (node == null) {
            return null;
        }
        if (node.getAchievement().getName().equals(achievementName)) {
            return node;
        }
        int comparison = achievementName.compareTo(node.getAchievement().getName());
        if (comparison < 0) {
            return findAchievement(node.getLeft(), achievementName);
        } else {
            return findAchievement(node.getRight(), achievementName);
        }
    }


    @Override
    public void onKeyReleased(KeyEvent event) {

        avatar.onKeyReleased(event);

        if (event.getCode() == KeyCode.L) {
            isAchievementMenuOpen = false;
            System.out.println("Ocultando logros");
        }
    }
}
