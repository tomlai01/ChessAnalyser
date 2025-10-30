package org.chessAnalyser.GUI;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import static org.chessAnalyser.util.Constants.TILE_SIZE;

public class Shadow extends StackPane {


    public Shadow() {
        Circle circle = new Circle((double) TILE_SIZE / 6, Color.DARKSLATEGREY);
        setOpacity(0.5);
        getChildren().add(circle);
    }

}
