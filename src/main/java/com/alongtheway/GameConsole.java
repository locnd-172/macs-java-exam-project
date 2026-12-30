package com.alongtheway;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import com.alongtheway.config.GameConstants;
import com.alongtheway.service.GameMenu;

/**
 * Handles console input and output for the game.
 */
public class GameConsole {

    /**
     * Maximum number of characters in a line before wrapping.
     */
    private static final int LINE_WIDTH = 120;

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
        printMessage(String.format(GameConstants.Messages.GAME_WELCOME, GameConstants.Defaults.GAME_TITLE));
        printMessage(GameConstants.Messages.GAME_MENU_INTRO);

        while (this.gameMenu.isRunning()) {
            if (this.gameMenu.isInMenu()) {
                this.output.println();
                printMessage(GameConstants.Messages.GAME_MENU);
            }

            this.output.print(GameConstants.Messages.GAME_PROMPT);
            if (!this.input.hasNextLine())
                break;

            String line = this.input.nextLine();
            printMessage(this.gameMenu.handle(line));
        }
    }

    /**
     * Prints game message with long lines wrapped.
     * 
     * @param message the message to print
     */
    private void printMessage(String message) {
        for (String line : message.split("\\R", -1)) {
            while (line.length() > LINE_WIDTH) {
                int end = line.lastIndexOf(' ', LINE_WIDTH);
                if (end < 0 || line.substring(0, end).isBlank()) {
                    end = LINE_WIDTH;
                }
                this.output.println(line.substring(0, end).stripTrailing());
                line = line.substring(end).stripLeading();
            }
            this.output.println(line);
        }
    }
}
