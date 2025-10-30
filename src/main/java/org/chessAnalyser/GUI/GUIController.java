package org.chessAnalyser.GUI;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import org.chessAnalyser.AppController;

import java.util.List;

public class GUIController extends Application {
    static AppController appController;

    public GUIController() {
        // No-argument constructor required by JavaFX
    }

    public GUIController(AppController appController) {
        GUIController.appController = appController;
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        ChessBoard chessBoard = new ChessBoard(this);
        root.setCenter(chessBoard);

//        // Create a MenuBar
//        MenuBar menuBar = new MenuBar();
//
//        // Create a Menu
//        Menu menu = new Menu("Options");
//
//        // Create MenuItems
//        MenuItem featureItem1 = new MenuItem("Feature 1");
//        featureItem1.setOnAction(e -> System.out.println("Feature 1 activated"));
//        MenuItem featureItem2 = new MenuItem("Feature 2");
//        featureItem2.setOnAction(e -> System.out.println("Feature 2 activated"));
//        MenuItem switchModeItem = new MenuItem("Switch Mode");
//        switchModeItem.setOnAction(e -> System.out.println("Switch Mode activated"));
//
//        // Add MenuItems to the Menu
//        menu.getItems().addAll(featureItem1, featureItem2, switchModeItem);
//
//        // Add the Menu to the MenuBar
//        menuBar.getMenus().add(menu);
//
//        // Add the MenuBar to the top of the BorderPane
//        root.setTop(menuBar);


        // Create a VBox for the buttons
//        VBox buttonPanel = new VBox();
//        buttonPanel.setSpacing(10);
//
//        // Add buttons to the VBox
//        Button featureButton1 = new Button("Feature 1");
//        featureButton1.setOnAction(e -> System.out.println("Feature 1 activated"));
//        Button featureButton2 = new Button("Feature 2");
//        featureButton2.setOnAction(e -> System.out.println("Feature 2 activated"));
//        Button switchModeButton = new Button("Switch Mode");
//        switchModeButton.setOnAction(e -> System.out.println("Switch Mode activated"));
//
//        buttonPanel.getChildren().addAll(featureButton1, featureButton2, switchModeButton);
//
//        // Add the VBox to the left side of the BorderPane
//        root.setLeft(buttonPanel);

        Scene scene = new Scene(root, 800, 800);
        primaryStage.setTitle("Chess Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public char[][] getBoard() {
        return appController.getBoard();
    }

    public boolean isWhiteTurn() {
        return appController.isWhiteTurn();
    }

    public List<int[]> getPieceMoves(int row, int col) {
        return appController.getPieceMoves(row, col);
    }

    public void move(int fromRow, int fromCol, int toRow, int toCol) {
        appController.move(fromRow, fromCol, toRow, toCol);
    }
}
