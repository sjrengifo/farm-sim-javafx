package org.icesi.integrativetaskii.screens;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Bounds;
import javafx.geometry.Rectangle2D;
import javafx.scene.paint.Color;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.text.Font;
import javafx.util.Duration;
import org.icesi.integrativetaskii.control.AnimalManagerCamel;
import org.icesi.integrativetaskii.control.StardewValleyMainController;
import org.icesi.integrativetaskii.model.*;

import java.util.ArrayList;
import java.util.List;

public class DesertScreen extends BaseScreen{

    private final int[][] mapMatrix;
    private final AnimalManagerCamel animalManagerCamel;
    private Avatar avatar;
    private Image portalImage;
    private int portalX = 7; // Nueva posición del portal
    private int portalY = 5;
    private AnimalManagerCamel animalManager;
    private Shovel shovel;
    private final List<Position> plantedPositions = new ArrayList<>(); // Lista de posiciones de las plantas
    private static final int BLOCK_SIZE = 64; // Usar un tamaño consistente
    private List<Item> itemsOnScreen;
    private Item selectedItem;
    private StardewValleyMainController mainController;


    private Cactus[] cactuss;

    public DesertScreen(Canvas canvas) {

            super(canvas);

            this.mapMatrix = new int[][]{
                    {3, 3, 5, 5, 5, 5, 5, 5, 1, 1, 1, 5, 5},
                    {2, 3, 3, 5, 5, 5, 5, 5, 5, 1, 5, 5, 5},
                    {1, 2, 3, 3, 5, 5, 5, 5, 5, 5, 5, 5, 5},
                    {1, 1, 2, 3, 3, 5, 5, 5, 5, 5, 5, 5, 5},
                    {1, 1, 1, 2, 3, 5, 5, 5, 5, 5, 5, 5, 5},
                    {1, 1, 1, 2, 3, 5, 5, 5, 5, 5, 5, 5, 5},
                    {1, 1, 2, 3, 3, 2, 0, 5, 5, 5, 5, 5, 5},
                    {1, 2, 3, 3, 5, 5, 5, 5, 5, 5, 5, 5, 5},
                    {2, 3, 3, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}

            };

        StardewValleyMainController controller = StardewValleyMainController.getInstance();
        this.inventory = controller.getInventory();

        this.avatar = new Avatar(canvas, mapMatrix, BLOCK_SIZE);
        this.portalImage = new Image(getClass().getResourceAsStream("/other/portal.gif"));
        this.animalManagerCamel = new AnimalManagerCamel(this::increaseScore, mapMatrix, BLOCK_SIZE);
        itemsOnScreen = new ArrayList<>();
        Position shovelPosition = new Position(300, 400);

        Timeline animalMovementTimeline = new Timeline(new KeyFrame(Duration.seconds(0.016), event -> {
            animalManagerCamel.moveAnimals(mapMatrix, BLOCK_SIZE);
        }));
        animalMovementTimeline.setCycleCount(Timeline.INDEFINITE);
        animalMovementTimeline.play();

        this.shovel = new Shovel(shovelPosition);

        itemsOnScreen.add(shovel);

        this.cactuss = new Cactus[] {
                new Cactus(new Position(300, 300)),
                new Cactus(new Position(200, 133)),
                new Cactus(new Position(150, 250))

        };
    }

    @Override
    public void paint() {


        for (Cactus cactus : cactuss) {
            if(cactus != null){
                checkCollisions(cactus);
            }
        }


        checkItemCollisions();
        mapCollitions();

        if (isAvatarOnPortal()) {
            StardewValleyMainController.SCREEN = 0;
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


        avatar.paint();

        for (Cactus cactus : cactuss) {
            if (!cactus.isDead()) {
                gc.drawImage(cactus.getImage(), cactus.getPosition().getX(), cactus.getPosition().getY(), 125, 125);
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


        animalManagerCamel.drawAnimals(gc);



        gc.setFill(Color.WHITE);
        gc.setFont(new Font("Arial", 20));
        gc.fillText("Score: " + score, 715, 30);


        if (isAchievementMenuOpen) {
            achievementTree.paint(gc, 100, 100);  // Dibuja el árbol de logros en el canvas
        }

        if (selectedItem instanceof Shovel) {
            Shovel shovel = (Shovel) selectedItem;
            drawDurabilityBar(gc, shovel.getDurability());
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
            case 5 -> desertBlock;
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
            animalManagerCamel.attackNearbyAnimals(avatar.getPosition());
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
            if (selectedItem instanceof Shovel && !shovel.isBroken()) {
                List<Cactus> remainingCactuss = new ArrayList<>(); // Lista temporal

                for (Cactus cactus : cactuss) {
                    if (cactus != null && calculateDistance(avatar.getPosition(), cactus.getPosition()) < 100) {
                        cactus.decreaseHealth(); // Reducir vida del árbol
                        shovel.decreaseDurability(); // Reducir durabilidad del pala

                        if (shovel.isBroken()) {
                            System.out.println("la pala se ha roto");
                            // removeItemFromInventory(shovel); // Elimina el ítem si es necesario
                        }

                        if (cactus.isDead()) {
                            if (!cactus.hasSpawnedCactusFruit()) {
                                spawncactusFruit(cactus.getPosition());
                                cactus.setHasSpawnedCactusFruit(true);
                            }
                        } else {
                            remainingCactuss.add(cactus); // Solo añadir árboles vivos
                        }
                    } else if (cactus != null) {
                        remainingCactuss.add(cactus); // Si no interactúa, conservar
                    }
                }

                cactuss = remainingCactuss.toArray(new Cactus[0]); // Convertir de vuelta a arreglo
            }
        }

        if (event.getCode() == KeyCode.R){
            repare(getSelectedItem());
        }
    }

    private void repairShovel() {
        // Encontrar las dos maderas en el inventario y eliminarlas
        int woodToRemove = 2;
        for (Slot slot : inventory.getInventorySlots()) {
            for (Item item : new ArrayList<>(slot.getItems())) {
                if (item instanceof Wood) {
                    if (item.getQuantity() >= 2) {
                        item.setQuantity(item.getQuantity() - woodToRemove);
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

    private void spawncactusFruit(Position position) {
        Position newPosition = new Position(position.getX(), position.getY());


        if (calculateDistance(position, avatar.getPosition()) < 100) {
            newPosition.setX(position.getX() + 100);
            newPosition.setY(position.getY() + 100);
        }

        CactusFruit cactusFruit = new CactusFruit(position);
        cactusFruit.setInteractable(false); // Inicialmente no interactuable
        itemsOnScreen.add(cactusFruit);

        // Retrasar interacción
        new Thread(() -> {
            try {
                Thread.sleep(700); // Aumenta el tiempo antes de hacerlo interactuable
                cactusFruit.setInteractable(true);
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
                if (item instanceof Shovel){
                    completeAchievement("Recoger pala del suelo");
                }
                break;
            }
        }
    }

    private void checkCollisions(Cactus cactus) {
        Rectangle2D avatarBounds = avatar.getAvatarBounds();
        Rectangle2D cactusBounds = cactus.getTrunkBounds();



        if (avatarBounds.intersects(cactusBounds)) {

            // Bloquear movimiento si deseas que el Avatar no atraviese el árbol
            if (avatarBounds.getMinY() < cactusBounds.getMinY()) {
                avatar.setPosition(new Position(avatar.getPosition().getX(), avatar.getPosition().getY()-10));

            } else if (avatarBounds.getMaxY() > cactusBounds.getMaxY()) {
                avatar.setPosition(new Position(avatar.getPosition().getX(), avatar.getPosition().getY()+10));

            } else if (avatarBounds.getMinX() < cactusBounds.getMinX()) {
                avatar.setPosition(new Position(avatar.getPosition().getX()-10, avatar.getPosition().getY()));

            } else if (avatarBounds.getMaxX() > cactusBounds.getMaxX()) {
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





