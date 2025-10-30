package org.chessAnalyser.GUI;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.util.Objects;

public class ChessPiece extends StackPane {
    private char type;
    private boolean color;
    private double mouseX, mouseY;
    private double oldX, oldY;

    public ChessPiece(char type, boolean color) {
        this.type = type;
        this.color = color;
        ImageView imageView = new ImageView(getImagePath(type, color));
        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        getChildren().add(imageView);
    }

    private String getImagePath(char type, boolean isWhite) {
        String color = isWhite ? "white" : "black";
        return Objects.requireNonNull(getClass().getResource("/images/" + color + "-" + Character.toLowerCase(type) + ".png")).toExternalForm();
    }

    public char getType() {
        return type;
    }

    public boolean getColor() {
        return color;
    }
}