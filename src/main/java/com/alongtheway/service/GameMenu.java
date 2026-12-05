package com.alongtheway.service;

import com.alongtheway.config.GameConstants;
import com.alongtheway.parser.MenuOption;

/**
 * Handles the main menu and directs input to the game service.
 */
public class GameMenu {

    /**
     * Service responsible for starting, loading, and running games.
     */
    private final GameService gameService;

    /**
     * Tracks whether the program should continue running.
     */
    private boolean running = true;

    /**
     * Creates the menu.
     *
     * @param gameService runs the games
     */
    public GameMenu(GameService gameService) {
        this.gameService = gameService;
    }

    /**
     * Handles player's input during the menu loop
     * or game loop if currently in game.
     *
     * @param input the player's line
     * @return the text to show
     */
    public String handle(String input) {
        if (this.gameService.isInGame()) {
            return this.gameService.handleInGame(input);
        }

        MenuOption option = MenuOption.fromInput(input);

        if (option == MenuOption.NEW_GAME) {
            return this.gameService.newGame();
        }

        if (option == MenuOption.LOAD_GAME) {
            return this.gameService.loadGame();
        }

        if (option == MenuOption.QUIT) {
            this.running = false;
            return GameConstants.Messages.GOODBYE;
        }

        return GameConstants.Messages.MENU_UNKNOWN;
    }

    /**
     * Checks whether the program is still running.
     *
     * @return false after quit in the menu
     */
    public boolean isRunning() {
        return this.running;
    }

    /**
     * Checks whether the player is in the menu loop.
     *
     * @return false while the player is in a game
     */
    public boolean isInMenu() {
        return !this.gameService.isInGame();
    }
}