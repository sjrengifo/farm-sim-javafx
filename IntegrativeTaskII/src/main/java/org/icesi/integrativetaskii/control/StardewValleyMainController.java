package org.icesi.integrativetaskii.control;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import org.icesi.integrativetaskii.model.*;
import org.icesi.integrativetaskii.screens.BaseScreen;
import org.icesi.integrativetaskii.screens.DesertScreen;
import org.icesi.integrativetaskii.screens.InitialScreen;
import org.icesi.integrativetaskii.screens.SecondScreen;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class StardewValleyMainController implements Initializable {

    @FXML
    private Canvas canvas;
    private GraphicsContext graphicsContext;
    private ArrayList<BaseScreen> screens;
    private boolean isRunning;
    public static int SCREEN = 0;
    private int selectedSlotIndex = 0;
    private static StardewValleyMainController instance;


    // Inventario
    @FXML
    private HBox inventoryBar; // Vincúlalo desde tu archivo FXML o inicialízalo en código

    @FXML
    private AnchorPane rootPane;

    public Inventory inventory;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.graphicsContext = canvas.getGraphicsContext2D();
        screens = new ArrayList<>(3);
        screens.add(new InitialScreen(canvas, this));
        screens.add(new DesertScreen(canvas));
        screens.add(new SecondScreen(canvas));
        for (BaseScreen screen : screens) {
            screen.setInventory(inventory);
        }

        initializeInventoryUI();
        initActions();

        for (BaseScreen screen : screens) {
            screen.setInventory(inventory);
        }

        isRunning = true;

        new Thread(() -> {
            while (isRunning) {
                Platform.runLater(() -> {
                    screens.get(SCREEN).paint();
                });
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }



    public void setRunning() {
        isRunning = false;
    }

    public void initActions() {
        canvas.setOnKeyPressed(event -> {
            screens.get(SCREEN).onKeyPressed(event);

            // Detectar movimiento entre slots del inventario
            switch (event.getCode()) {
                case A: // Mover a la izquierda
                    moveInventorySelectionUI(-1);
                    break;
                case D: // Mover a la derecha
                    moveInventorySelectionUI(1);
                    break;
                default:
                    break;
            }
        });

        canvas.setOnKeyReleased(event -> {
            screens.get(SCREEN).onKeyReleased(event);
        });
    }

    public void initializeInventoryUI() {
        inventory = new Inventory(5);
        inventoryBar = new HBox(10); // Espaciado entre slots

        for (int i = 0; i < inventory.getInventorySlots().size(); i++) {
            StackPane slotPane = new StackPane();
            Rectangle slotBackground = new Rectangle(50, 50, Color.BROWN);
            slotBackground.setStroke(Color.BLACK);

            slotPane.getChildren().add(slotBackground);
            inventoryBar.getChildren().add(slotPane);
        }



        inventoryBar.setLayoutX(500);
        inventoryBar.setLayoutY(canvas.getHeight() - 70);

        rootPane.getChildren().add(inventoryBar);

        inventory.setOnInventoryChangeListener(this::updateInventoryUI);
    }


    private void updateInventoryUI(Slot slot) {
        int slotIndex = inventory.getInventorySlots().indexOf(slot);
        if (slotIndex == -1) return;

        // Obtener el StackPane del slot correspondiente
        StackPane slotPane = (StackPane) inventoryBar.getChildren().get(slotIndex);

        // Limpiar el contenido actual
        slotPane.getChildren().clear();

        // Dibujar el fondo
        Rectangle slotBackground = new Rectangle(50, 50);
        slotBackground.setFill(Color.BROWN);
        slotBackground.setStroke(Color.BLACK);
        slotPane.getChildren().add(slotBackground);

        // Dibujar ícono y cantidad si el slot contiene un ítem
        if (!slot.isEmpty()) {
            // Icono del ítem
            ImageView itemIcon = new ImageView(slot.getFirstItem().getIcon());
            itemIcon.setFitWidth(40);
            itemIcon.setFitHeight(40);
            slotPane.getChildren().add(itemIcon);

            // Número de cantidad
            Text itemCount = new Text(String.valueOf(slot.getFirstItem().getQuantity())); // Obtén la cantidad actualizada
            itemCount.setFill(Color.WHITE);
            itemCount.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

            // Ajustar la posición del número usando StackPane.setAlignment
            StackPane.setAlignment(itemCount, Pos.BOTTOM_RIGHT); // Parte inferior derecha
            StackPane.setMargin(itemCount, new Insets(0, 5, 5, 0)); // Márgenes para ajustar posición
            slotPane.getChildren().add(itemCount);
        }
    }

    public void updateAvailableSlotsUI() {
        // Recorre todos los slots del inventario
        for (int i = 0; i < inventory.getInventorySlots().size(); i++) {
            Slot slot = inventory.getInventorySlots().get(i);

            // Obtener el StackPane del slot correspondiente
            StackPane slotPane = (StackPane) inventoryBar.getChildren().get(i);

            // Limpiar el contenido actual del slot
            slotPane.getChildren().clear();

            // Dibujar el fondo del slot
            Rectangle slotBackground = new Rectangle(50, 50);
            slotBackground.setFill(Color.BROWN);  // Color de fondo
            slotBackground.setStroke(Color.BLACK);  // Bordes del slot
            slotPane.getChildren().add(slotBackground);

            // Si el slot contiene un ítem, dibujar el ítem visualmente
            if (!slot.isEmpty()) {
                // Icono del ítem
                ImageView itemIcon = new ImageView(slot.getFirstItem().getIcon());
                itemIcon.setFitWidth(40);
                itemIcon.setFitHeight(40);
                slotPane.getChildren().add(itemIcon);

                // Mostrar la cantidad del ítem
                Text itemCount = new Text(String.valueOf(slot.getFirstItem().getQuantity()));
                itemCount.setFill(Color.WHITE);
                itemCount.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
                StackPane.setAlignment(itemCount, Pos.BOTTOM_RIGHT);
                StackPane.setMargin(itemCount, new Insets(0, 5, 5, 0));
                slotPane.getChildren().add(itemCount);
            }
        }
    }


    private void moveInventorySelectionUI(int direction) {
        int nextSlot = selectedSlotIndex + direction;
        if (nextSlot >= 0 && nextSlot < inventoryBar.getChildren().size()) {
            selectedSlotIndex = nextSlot;

            // Actualizar visualmente el borde del slot seleccionado
            for (int i = 0; i < inventoryBar.getChildren().size(); i++) {
                StackPane slotPane = (StackPane) inventoryBar.getChildren().get(i);
                Rectangle slotBackground = (Rectangle) slotPane.getChildren().get(0);
                slotBackground.setStroke(i == selectedSlotIndex ? Color.WHITE : Color.BLACK);
            }
        }

        // Actualizar el ítem seleccionado en la pantalla actual
        Item selectedItem = getSelectedItem();
        if (StardewValleyMainController.SCREEN == 0) {
            InitialScreen initialScreen = (InitialScreen) screens.get(0);
            initialScreen.setSelectedItem(selectedItem);
        }

        if (StardewValleyMainController.SCREEN == 2) {
            SecondScreen secondScreen = (SecondScreen) screens.get(2);
            secondScreen.setSelectedItem(selectedItem);
        }

        if (StardewValleyMainController.SCREEN == 1) {
            DesertScreen desertScreen = (DesertScreen) screens.get(1);
            desertScreen.setSelectedItem(selectedItem);
        }
    }

    public Item getSelectedItem() {
        if (selectedSlotIndex >= 0 && selectedSlotIndex < inventory.getInventorySlots().size()) {
            Slot selectedSlot = inventory.getInventorySlots().get(selectedSlotIndex);
            if (!selectedSlot.isEmpty()) {
                return selectedSlot.getFirstItem(); // Devuelve el primer ítem del slot
            }
        }
        return null; // Retorna null si no hay ítem seleccionado o si el slot está vacío
    }


    public Inventory getInventory() {
        return inventory;
    }

    public static StardewValleyMainController getInstance() {
        if (instance == null) {
            instance = new StardewValleyMainController();
        }
        return instance;
    }
}