package com.alongtheway;

import com.alongtheway.config.GameConstants;
import com.alongtheway.service.GameMenu;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Handles console input and output for the game.
 */
public class GameConsole {

    /**
     * Reads the input entered by the player.
     */
    private final Scanner input;

    /**
     * Prints game messages and prompts to the console.
     */
    private final PrintStream output;

    /**
     * Handles menu options and directs input to the game service.
     */
    private final GameMenu gameMenu;

    /**
     * Creates the console.
     *
     * @param input    where the player types
     * @param output   where the game prints
     * @param gameMenu understands the player's input
     */
    public GameConsole(InputStream input, PrintStream output, GameMenu gameMenu) {
        this.input = new Scanner(input);
        this.output = output;
        this.gameMenu = gameMenu;
    }

    /**
     * Starts the console loop and handles the player's input.
     */
    public void start() {
        this.output.println(GameConstants.Defaults.GAME_TITLE);

        while (this.gameMenu.isRunning()) {
            if (this.gameMenu.isInMenu()) {
                this.output.println();
                this.output.println(GameConstants.Messages.MENU);
            }

            this.output.print(GameConstants.Messages.PROMPT);
            if (!this.input.hasNextLine())
                break;

            String line = this.input.nextLine();
            this.output.println(this.gameMenu.handle(line));
        }
    }
}