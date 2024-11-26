package org.icesi.integrativetaskii.screens;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Bounds;
import javafx.geometry.Rectangle2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;
import org.icesi.integrativetaskii.control.AnimalManager;
import org.icesi.integrativetaskii.control.AnimalManagerCamel;
import org.icesi.integrativetaskii.control.StardewValleyMainController;
import org.icesi.integrativetaskii.model.*;

import java.util.ArrayList;
import java.util.List;

public class InitialScreen extends BaseScreen {

    private final int[][] mapMatrix;
    private Avatar avatar;
    private Image portalImage;
    private int portalX = 5;
    private int portalY = 5;
    private AnimalManager animalManager;
    private AnimalManagerCamel animalManagerCamel;
    private Image scareCrow;
    private Axe axe;
    private boolean drawPlant = false;
    private Position plantPosition = null;
    private int tempAvatarPosX = 0;
    private int tempAvatarPosY = 0;
    private final List<Position> plantedPositions = new ArrayList<>(); // Lista de posiciones de las plantas
    private static final int BLOCK_SIZE = 64; // Usar un tamaño consistente
    private List<Item> itemsOnScreen;
    private Item selectedItem;
    private StardewValleyMainController mainController;
    private Tree[] trees;

    public InitialScreen(Canvas canvas, StardewValleyMainController controller) {
        super(canvas);
        this.mainController = controller;  // Guardamos la instancia del controlador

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

        this.avatar = new Avatar(canvas, mapMatrix, BLOCK_SIZE);
        this.portalImage = new Image(getClass().getResourceAsStream("/other/portal.gif"));
        this.scareCrow = new Image(getClass().getResourceAsStream("/other/scareCrow.png"));
        this.animalManager = new AnimalManager(this::increaseScore, mapMatrix, BLOCK_SIZE);
        this.animalManagerCamel = new AnimalManagerCamel(this::increaseScore, mapMatrix, BLOCK_SIZE);
        itemsOnScreen = new ArrayList<Item>();
        Position axePosition = new Position(400,450);

        // Timeline para movimiento suave
        Timeline animalMovementTimeline = new Timeline(new KeyFrame(Duration.seconds(0.016), event -> {
            animalManager.moveAnimals(mapMatrix, BLOCK_SIZE); // Movimiento suave
        }));
        animalMovementTimeline.setCycleCount(Timeline.INDEFINITE);
        animalMovementTimeline.play();

        this.axe = new Axe(axePosition);
        StackPane root = new StackPane();

        itemsOnScreen.add(axe);

        this.trees = new Tree[] {
                new Tree(new Position(400, 300)),
                new Tree(new Position(100, 133)),
                new Tree(new Position(50, 250))

        };


    }


    @Override
    public void paint() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        for (Tree tree : trees) {
            if(tree != null){
            checkCollisions(tree);
            }
        }


        checkItemCollisions();
        mapCollitions();

        if (isAvatarOnPortal()) {
            StardewValleyMainController.SCREEN = 1;
            achievementTree.addAchievement(new Achievement("Cambiar de escenario"));
        }
        //gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());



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

        avatar.paint();

        for (Tree tree : trees) {
            if (!tree.isDead()) {
                gc.drawImage(tree.getImage(), tree.getPosition().getX(), tree.getPosition().getY(), 125, 125);
            }
        }




        for (Item item : itemsOnScreen) {
            if (item != null) {
                gc.drawImage(item.getIcon(), item.getPosition().getX(), item.getPosition().getY(), 45, 45);
            }
        }

        for (Position position : plantedPositions) {
            gc.drawImage(crespoPlant, position.getX(), position.getY(), 64, 64);
        }


        animalManager.drawAnimals(gc);



        gc.setFill(Color.WHITE);
        gc.setFont(new Font("Arial", 20));
        gc.fillText("Score: " + score, 715, 30);


        if (isAchievementMenuOpen) {
            achievementTree.paint(gc, 100, 100);  // Dibuja el árbol de logros en el canvas
        }

        if (selectedItem instanceof Axe) {
            Axe axe = (Axe) selectedItem;
            drawDurabilityBar(gc, axe.getDurability());
        }
    }

    private void drawDurabilityBar(GraphicsContext gc, int durability) {
        int barWidth = 150;
        int barHeight = 20;
        int x = 20; // Posición en pantalla
        int y = (int) canvas.getHeight() - 40;

        // Fondo de la barra
        gc.setFill(Color.RED);
        gc.fillRect(x, y, barWidth, barHeight);

        // Durabilidad restante
        gc.setFill(Color.GREEN);
        int filledWidth = (int) (barWidth * (durability / 100.0));
        gc.fillRect(x, y, filledWidth, barHeight);

        // Borde de la barra
        gc.setStroke(Color.BLACK);
        gc.strokeRect(x, y, barWidth, barHeight);
    }

    private void repare(Item item) {
        item.setDurability(100);
        drawDurabilityBar(canvas.getGraphicsContext2D(), item.getDurability()); // Redibujar la barra
    }

    public double calculateDistance(Position from, Position to){
        return Math.sqrt(
                Math.pow(from.getX() - to.getX(), 2) + Math.pow(from.getY() - to.getY(), 2)
        );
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
        int blockSize = 55;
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

        if (event.getCode() == KeyCode.P) {
            // Verificar si se puede plantar una nueva planta
            if (canDrawPlant()) {
                Position newPlantPosition = new Position(avatar.getPosition().getX(), avatar.getPosition().getY());
                plantedPositions.add(newPlantPosition); // Agregar la nueva planta a la lista
                increaseScore();
                completeAchievement("Plantar el primer cultivo");
                System.out.println("Nueva planta añadida en: " + newPlantPosition);
            } else {
                System.out.println("No se puede plantar aquí.");
            }
        }

        if (event.getCode() == KeyCode.C) {
            if (selectedItem instanceof Axe && !axe.isBroken()) {
                List<Tree> remainingTrees = new ArrayList<>(); // Lista temporal

                for (Tree tree : trees) {
                    if (tree != null && calculateDistance(avatar.getPosition(), tree.getPosition()) < 100) {
                        tree.decreaseHealth(); // Reducir vida del árbol
                        axe.decreaseDurability(); // Reducir durabilidad del hacha

                        if (axe.isBroken()) {
                            System.out.println("El hacha se ha roto");
                            // removeItemFromInventory(axe); // Elimina el ítem si es necesario
                        }

                        if (tree.isDead()) {
                            if (!tree.hasSpawnedWood()) {
                                spawnWood(tree.getPosition());
                                tree.setHasSpawnedWood(true); // Marcar que ya generó madera
                            }
                        } else {
                            remainingTrees.add(tree); // Solo añadir árboles vivos
                        }
                    } else if (tree != null) {
                        remainingTrees.add(tree); // Si no interactúa, conservar
                    }
                }

                trees = remainingTrees.toArray(new Tree[0]); // Convertir de vuelta a arreglo
            }
        }

        if (event.getCode() == KeyCode.R){
            repairAxe();
        }
    }

    private void repairAxe() {
        // Encontrar las dos maderas en el inventario y eliminarlas
        int woodToRemove = 2;
        for (Slot slot : inventory.getInventorySlots()) {
            for (Item item : new ArrayList<>(slot.getItems())) {
                if (item instanceof Wood) {
                    if (item.getQuantity() >= 2) {
                        item.setQuantity(item.getQuantity() - woodToRemove); // Eliminar la madera del inventario
                        repare(getSelectedItem());
                        mainController.updateAvailableSlotsUI();
                        if (item.getQuantity() <= 0) {
                            //slot.setItem(null);
                            //slot.removeItem(item); // Eliminar la madera del inventario
                        }
                    }
                }
            }
        }
    }

    public void removeItemFromInventory(Item item) {
        for (Slot slot : inventory.getInventorySlots()) { // Itera por todos los slots
            if (slot.getItems().contains(item)) { // Verifica si el ítem está en este slot
                slot.removeItem(item); // Elimina el ítem del slot
                break; // Sale del bucle al encontrar y eliminar el ítem
            }
        }
    }

    private void spawnWood(Position position) {
        Position newPosition = new Position(position.getX(), position.getY());

        // Mover la madera más lejos del avatar
        if (calculateDistance(position, avatar.getPosition()) < 100) {
            newPosition.setX(position.getX() + 100);
            newPosition.setY(position.getY() + 100);
        }

        Wood wood = new Wood(position);
        wood.setInteractable(false); // Inicialmente no interactuable
        itemsOnScreen.add(wood);

        // Retrasar interacción
        new Thread(() -> {
            try {
                Thread.sleep(700); // Aumenta el tiempo antes de hacerlo interactuable
                wood.setInteractable(true);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }


    private boolean canDrawPlant() {
        int blockSize = BLOCK_SIZE;
        int col = (int) ((avatar.getPosition().getX() + blockSize / 2) / blockSize); // Centrar el cálculo
        int row = (int) ((avatar.getPosition().getY() + blockSize / 2) / blockSize); // Centrar el cálculo

        // Validar si las coordenadas están dentro de los límites de la matriz
        if (row < 0 || row >= mapMatrix.length || col < 0 || col >= mapMatrix[0].length) {
            return false;
        }

        // Verificar si el bloque actual es un rockBlock
        if (mapMatrix[row][col] != 2) {
            return false;
        }

        // Verificar si ya hay una planta en la posición
        for (Position plant : plantedPositions) {
            if (plant.getX() == col * blockSize && plant.getY() == row * blockSize) {
                return false; // Ya hay una planta aquí
            }
        }

        return true;
    }

    private void highlightCurrentBlock(GraphicsContext gc) {
        int blockSize = BLOCK_SIZE;
        int col = (int) ((avatar.getPosition().getX() + blockSize / 2) / blockSize);
        int row = (int) ((avatar.getPosition().getY() + blockSize / 2) / blockSize);

        if (row >= 0 && row < mapMatrix.length && col >= 0 && col < mapMatrix[0].length) {
            gc.setFill(Color.YELLOW);
            gc.fillRect(col * blockSize, row * blockSize, blockSize, blockSize);
        }
    }


    private void alignAvatarToGrid() {
        double alignedX = Math.round(avatar.getPosition().getX() / BLOCK_SIZE) * BLOCK_SIZE;
        double alignedY = Math.round(avatar.getPosition().getY() / BLOCK_SIZE) * BLOCK_SIZE;
        avatar.setPosition(new Position(alignedX, alignedY));
    }

    private void drawGrid(GraphicsContext gc) {
        gc.setStroke(Color.RED);
        for (int i = 0; i < canvas.getWidth(); i += BLOCK_SIZE) {
            gc.strokeLine(i, 0, i, canvas.getHeight());
        }
        for (int j = 0; j < canvas.getHeight(); j += BLOCK_SIZE) {
            gc.strokeLine(0, j, canvas.getWidth(), j);
        }
    }

    private void debugCoordinates() {
        int blockSize = BLOCK_SIZE;
        double avatarX = avatar.getPosition().getX();
        double avatarY = avatar.getPosition().getY();
        int col = (int) (avatarX / blockSize);
        int row = (int) (avatarY / blockSize);

        System.out.println("Avatar Pos: (" + avatarX + ", " + avatarY + ")");
        System.out.println("Avatar Block: (" + row + ", " + col + ")");
        System.out.println("Block Type: " + (row >= 0 && row < mapMatrix.length && col >= 0 && col < mapMatrix[0].length
                ? mapMatrix[row][col] : "Out of bounds"));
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

    public void checkItemCollisions() {
        if (avatar == null || itemsOnScreen == null || inventory == null) {
            System.err.println("Referencia nula detectada en checkItemCollisions");

            return;
        }

        Bounds avatarBounds = avatar.getCollisionBounds();
        for (Item item : new ArrayList<>(itemsOnScreen)) {
            if (item != null && item instanceof Wood && !((Wood) item).isInteractable()) {
                continue; // Ignorar madera no interactuable
            }

            if (item != null && avatarBounds.intersects(item.getCollisionBounds())) {
                if (item instanceof Wood && calculateDistance(item.getPosition(), avatar.getPosition()) < 50) {
                    continue; // Evitar recoger si el avatar sigue muy cerca
                }
                inventory.addItemToInventory(item);
                itemsOnScreen.remove(item);
                if (item instanceof Axe){
                    completeAchievement("Recoger hacha del suelo");
                }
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

    public void setSelectedItem(Item item) {
        this.selectedItem = item;
        System.out.println("Selected item in InitialScreen: " + (item != null ? item.getName() : "None"));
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

    public Item getSelectedItem() {
        return selectedItem;
    }
}
