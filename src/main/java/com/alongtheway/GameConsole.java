package com.alongtheway;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import com.alongtheway.config.GameConstants;
import com.alongtheway.service.GameService;

public class GameConsole {

	private final Scanner input;
	private final PrintStream output;
	private final GameService gameService;

	/**
	 * Creates the console.
	 *
	 * @param input       where the player types
	 * @param output      where the game prints
	 * @param gameService understands the player's input
	 */
	public GameConsole(InputStream input, PrintStream output, GameService gameService) {
		this.input = new Scanner(input);
		this.output = output;
		this.gameService = gameService;
	}

	public void start() {
		this.output.println(GameConstants.Defaults.GAME_TITLE);

		String name = askName();

		this.output.println(this.gameService.init(name));

		while (this.gameService.isRunning()) {
			this.output.print(GameConstants.Messages.PROMPT);
			if (!this.input.hasNextLine())
				break;

			String line = this.input.nextLine();
			this.output.println(this.gameService.handle(line));
		}
	}

	/**
	 * Asks for the player's name.
	 *
	 * @return the typed name, or default name
	 */
	private String askName() {
		this.output.print(GameConstants.Messages.ASK_NAME);

		if (this.input.hasNextLine()) {
			String name = this.input.nextLine().trim();
			if (!name.isEmpty()) {
				return name;
			}
		}
		return GameConstants.Defaults.PLAYER_NAME;
	}
}
