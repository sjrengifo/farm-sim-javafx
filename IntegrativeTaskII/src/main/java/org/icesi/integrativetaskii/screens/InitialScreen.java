package org.icesi.integrativetaskii.screens;

import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import org.icesi.integrativetaskii.control.StardewValleyMainController;
import org.icesi.integrativetaskii.model.*;
import org.icesi.integrativetaskii.util.*;

public class InitialScreen extends BaseScreen {

    private Avatar avatar;

    public InitialScreen(Canvas canvas) {
        super(canvas);
        this.avatar = new Avatar(super.canvas);
    }

    @Override
    public void paint(){
        super.gc.setFill(Color.BLACK);
        super.gc.fillRect(0, 0, super.canvas.getWidth(), super.canvas.getHeight());
        avatar.paint();

        IDistance iDistance = (from, to) -> {
            return Math.sqrt(
                    Math.pow(from.getX() - to.getX(), 2) +
                            Math.pow(from.getY() - to.getY(), 2)
            );
        };

    }

    @Override
    public void onKeyPressed(KeyEvent event){
        avatar.setOnKeyPressed(event);

        if (event.getCode() == KeyCode.SPACE){
            StardewValleyMainController.SCREEN = 1;
        }
    }

    @Override
    public void onKeyReleased(KeyEvent event){
        avatar.onKeyReleased(event);
    }

}
