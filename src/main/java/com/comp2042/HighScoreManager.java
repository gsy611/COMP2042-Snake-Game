
package com.comp2042;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Stores the best score in a plain-text file so it survives between sessions.
 *
 * <p>The default file is {@code ~/.advanced-snake/highscore.txt}. Every call reads or writes the
 * file directly; nothing is cached.
 */
public class HighScoreManager {

    /**
     * File that holds the high score.
     */
    private final Path filePath;

    /**
     * Creates a manager that uses the default file in the user's home directory.
     */
    public HighScoreManager() {
        this(Path.of(
                System.getProperty("user.home"),
                ".advanced-snake",
                "highscore.txt"
        ));
    }

    /**
     * Creates a manager that uses a custom file (e.g. for tests).
     *
     * @param filePath file that holds the high score
     */
    public HighScoreManager(Path filePath) {
        this.filePath = filePath;
    }

    /**
     * Reads the saved high score.
     *
     * @return the saved score, or 0 if the file is missing or does not contain a number;
     *         negative values are treated as 0
     * @throws IOException if the file exists but cannot be read
     */
    public int loadHighScore() throws IOException {
        if (!Files.exists(filePath)) {
            return 0;
        }

        String content = Files.readString(filePath).trim();

        try {
            int highScore = Integer.parseInt(content);
            return Math.max(highScore, 0);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Saves a score if it beats the current high score, creating missing parent directories.
     *
     * @param score score to compare and possibly save
     * @return {@code true} if the file was updated, {@code false} if {@code score} did not exceed
     *         the saved value
     * @throws IllegalArgumentException if {@code score} is negative
     * @throws IOException              if the file cannot be read or written
     */
    public boolean updateHighScore(int score) throws IOException {
        if (score < 0) {
            throw new IllegalArgumentException(
                    "Score cannot be negative."
            );
        }

        int currentHighScore = loadHighScore();

        if (score > currentHighScore) {
            Path parent = filePath.getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            Files.writeString(filePath, String.valueOf(score));
            return true;
        }

        return false;
    }
}

