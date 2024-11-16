package org.icesi.integrativetaskii.control;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.icesi.integrativetaskii.model.Avatar;
import org.icesi.integrativetaskii.model.Position;
import org.icesi.integrativetaskii.model.Tree;
import org.icesi.integrativetaskii.screens.BaseScreen;
import org.icesi.integrativetaskii.screens.InitialScreen;
import org.icesi.integrativetaskii.screens.SecondScreen;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class StardewValleyMainController implements Initializable {

    @FXML
    private Canvas canvas;
    private GraphicsContext graphicsContext;
    private ArrayList<BaseScreen> screens;
    private boolean isRunning;
    public static int SCREEN = 0;

    // Inventario
    @FXML
    private HBox inventoryBar; // Vincúlalo desde tu archivo FXML o inicialízalo en código
    private int currentSlot = 0;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.graphicsContext = canvas.getGraphicsContext2D();
        screens = new ArrayList<>(2);
        screens.add(new InitialScreen(canvas));
        screens.add(new SecondScreen(canvas));

        // Inicializar inventario
        initializeInventory();

        initActions();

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
                    moveInventorySelection(-1);
                    break;
                case D: // Mover a la derecha
                    moveInventorySelection(1);
                    break;
                default:
                    break;
            }
        });

        canvas.setOnKeyReleased(event -> {
            screens.get(SCREEN).onKeyReleased(event);
        });
    }

    // Métodos del inventario
    private void initializeInventory() {
        // Crear barra de inventario si no está vinculada desde FXML
        if (inventoryBar == null) {
            inventoryBar = new HBox();
        }

        // Crear slots
        for (int i = 0; i < 6; i++) {
            StackPane slotPane = new StackPane();
            Rectangle slot = new Rectangle(50, 50); // Tamaño del slot
            slot.setStroke(Color.BLACK);
            slot.setFill(Color.BROWN);
            slotPane.getChildren().add(slot);
            inventoryBar.getChildren().add(slotPane);
        }

        // Seleccionar el primer slot
        highlightSlot(currentSlot);
    }

    private void highlightSlot(int slotIndex) {
        // Restablecer el estilo de todos los slots
        for (int i = 0; i < inventoryBar.getChildren().size(); i++) {
            StackPane slotPane = (StackPane) inventoryBar.getChildren().get(i);
            Rectangle slot = (Rectangle) slotPane.getChildren().get(0);
            slot.setStroke(Color.BLACK); // Restablecer el borde
        }

        // Resaltar el slot actual
        StackPane selectedSlotPane = (StackPane) inventoryBar.getChildren().get(slotIndex);
        Rectangle selectedSlot = (Rectangle) selectedSlotPane.getChildren().get(0);
        selectedSlot.setStroke(Color.WHITE); // Resaltar con amarillo
    }

    private void moveInventorySelection(int direction) {
        int nextSlot = currentSlot + direction;

        if (nextSlot >= 0 && nextSlot < inventoryBar.getChildren().size()) {
            currentSlot = nextSlot;
            highlightSlot(currentSlot);
        }
    }




}