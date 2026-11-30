package com.comp2042;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Owns the application's windows: the main-menu stage and the game stage.
 */
public class ViewManager {
    /**
     * Window that shows the main menu.
     */

    private Stage primaryStage = new Stage();
    /**
     * Root node of the main-menu scene, loaded from FXML.
     */
    private AnchorPane root;
    /**
     * Window that shows the running game; {@code null} until {@link #initGameStage()}.
     */
    private Stage gameStage;
    /**
     * Icon shared by both windows.
     */
    private Image snakeLogo = new Image("resources/views/res/SnakeLogoWhite.png");
    /**
     * Creates a view manager. No window is shown until {@link #initalizeMainMenu()} is called.
     */
    public ViewManager() {
    }
    /**
     * Loads {@code MainMenu.fxml} and shows it in the primary stage (fixed size, titled "Snake Game").
     *
     * <p>An {@link IOException} while loading the FXML is printed to the standard error stream.
     */
    public void initalizeMainMenu() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("/resources/views/MainMenu.fxml"));
            root = loader.load();
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        Scene mainScene = new Scene(root);

        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false);
        primaryStage.getIcons().add(snakeLogo);
        primaryStage.setTitle("Snake Game");
        primaryStage.show();
    }

    /**
     * Returns the main-menu stage.
     *
     * @return the primary stage
     */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Creates a new fixed-size game stage, replacing any previous one. The scene is set by the caller.
     */
    public void initGameStage() {
        gameStage = new Stage();
        gameStage.setTitle("Snake Game");
        gameStage.getIcons().add(snakeLogo);
        gameStage.setResizable(false);
    }

    /**
     * Returns the current game stage.
     *
     * @return the game stage, or {@code null} if {@link #initGameStage()} has not been called
     */
    public Stage getGameStage() {
        return gameStage;
    }
}
