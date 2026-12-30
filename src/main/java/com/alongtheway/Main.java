package com.alongtheway;

import com.alongtheway.config.GameConstants;
import com.alongtheway.service.GameMenu;
import com.alongtheway.service.GameService;

import java.io.IOException;

/**
 * Starts the game and creates the required objects.
 */
public class Main {

    /**
     * Starts the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        try {
            GameService gameService = new GameService();
            GameMenu gameMenu = new GameMenu(gameService);
            GameConsole console = new GameConsole(System.in, System.out, gameMenu);

            console.start();

        } catch (IOException e) {
            System.err.printf((GameConstants.Messages.ERROR_STARTUP_FAILED) + "%n", e.getMessage());
        }
    }
}