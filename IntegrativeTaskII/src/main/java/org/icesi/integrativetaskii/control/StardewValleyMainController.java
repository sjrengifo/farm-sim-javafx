package org.icesi.integrativetaskii.control;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.icesi.integrativetaskii.screens.BaseScreen;
import org.icesi.integrativetaskii.screens.InitialScreen;
import org.icesi.integrativetaskii.screens.SecondScreen;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class StardewValleyMainController implements Initializable {

    @FXML
    private Canvas canvas;
    @FXML
    private ImageView itemFirst;
    @FXML
    private ImageView  itemSecond;
    @FXML
    private ImageView  itemThird;
    @FXML
    private ImageView  itemFourth;
    @FXML
    private ImageView  itemFifth;
    private GraphicsContext graphicsContext;
    private ArrayList<BaseScreen> screens;
    private boolean isRunning;
    public static int SCREEN = 0;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.graphicsContext = canvas.getGraphicsContext2D();
        screens = new ArrayList<>(2);
        screens.add(new InitialScreen(canvas));
        screens.add(new SecondScreen(canvas));
        Image image = new Image(getClass().getResourceAsStream("/other/whiteBlock.png"));
        itemFirst.setImage(image);
        itemSecond.setImage(image);
        itemThird.setImage(image);
        itemFourth.setImage(image);
        itemFifth.setImage(image);

        initActions();

        isRunning = true;

        new Thread(() -> {
            while (isRunning){
                Platform.runLater( () -> {
                    screens.get(SCREEN).paint();
                });
                try {
                    Thread.sleep(100);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }).start();

    }

    public void setRunning(){
        isRunning = false;
    }

    public void initActions(){
        canvas.setOnKeyPressed(event -> {
            screens.get(SCREEN).onKeyPressed(event);
        });

        canvas.setOnKeyReleased(event -> {
            screens.get(SCREEN).onKeyReleased(event);
        });
    }
}