package org.icesi.integrativetaskii;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.icesi.integrativetaskii.control.StardewValleyMainController;

import java.io.IOException;

public class StardewValleyMain extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(StardewValleyMain.class.getResource("game-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setTitle("Stardew Valley");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> {
            StardewValleyMainController controller = fxmlLoader.getController();
            controller.setRunning();
        });
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}