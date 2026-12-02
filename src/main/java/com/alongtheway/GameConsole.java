package com.alongtheway;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import com.alongtheway.config.GameConstants;
import com.alongtheway.service.GameMenu;

public class GameConsole {

    private final Scanner input;
    private final PrintStream output;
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
