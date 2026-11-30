package com.comp2042;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * JavaFX entry point of the Snake game.
 *
 * <p>Creates the shared {@link ViewManager} and shows the main menu.
 */
public class Main extends Application {

    /**
     * Shared view manager, created in {@link #start(Stage)}.
     */
    private static ViewManager viewManager;

    /**
     * Creates the {@link ViewManager} and displays the main menu.
     *
     * @param primaryStage stage supplied by JavaFX (unused; {@code ViewManager} owns its own stages)
     */
    @Override
    public void start(Stage primaryStage) {
        viewManager = new ViewManager();
        viewManager.initalizeMainMenu();
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Returns the shared view manager.
     *
     * @return the view manager, or {@code null} before the application has started
     */
    public static ViewManager getViewManager() {
        return viewManager;
    }
}
