package com.alongtheway.config;

import com.alongtheway.config.constants.*;

/**
 * Groups the constants used throughout the game.
 */
public final class GameConstants {

    /**
     * Prevents creating instances of this class.
     */
    private GameConstants() {
    }

    /**
     * Contains the default game settings.
     */
    public static final class Defaults {

        private Defaults() {
        }

        /**
         * Title displayed for the game.
         */
        public static final String GAME_TITLE = "Somewhere Along the Way";

        /**
         * Directory used to store saved games.
         */
        public static final String SAVE_DIRECTORY = "saves";

        /**
         * Default name given to the player.
         */
        public static final String PLAYER_NAME = "Traveler";

        /**
         * Maximum number of items the player can carry.
         */
        public static final int INVENTORY_CAPACITY = 2;
    }

    /**
     * Provides access to common text constants.
     */
    public static final class Text extends TextConstants {
        private Text() {
        }
    }

    /**
     * Provides access to assessment constants.
     */
    public static final class Assessment extends AssessmentConstants {
        private Assessment() {
        }
    }

    /**
     * Provides access to report constants.
     */
    public static final class Report extends ReportConstants {
        private Report() {
        }
    }

    /**
     * Provides access to command constants.
     */
    public static final class Commands extends CommandConstants {
        private Commands() {
        }
    }

    /**
     * Provides access to game message constants.
     */
    public static final class Messages extends MessageConstants {
        private Messages() {
        }
    }

    /**
     * Provides access to resource file paths.
     */
    public static final class Resources extends ResourceConstants {
        private Resources() {
        }
    }

    /**
     * Contains constants related to the player's journal.
     */
    public static final class Journal {

        private Journal() {
        }

        /**
         * Message displayed when the journal has no entries.
         */
        public static final String EMPTY_MESSAGE = "Your journal is empty.";

        /**
         * Header displayed at the start of the journal.
         */
        public static final String HEADER = "===== YOUR JOURNAL =====\n";
    }

}