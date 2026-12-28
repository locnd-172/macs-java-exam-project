package com.alongtheway.config;

import com.alongtheway.config.constants.AssessmentConstants;
import com.alongtheway.config.constants.CommandConstants;
import com.alongtheway.config.constants.JournalConstants;
import com.alongtheway.config.constants.MessageConstants;
import com.alongtheway.config.constants.ReportConstants;
import com.alongtheway.config.constants.ResourceConstants;
import com.alongtheway.config.constants.TextConstants;

/**
 * Groups the constants used throughout the game.
 */
public final class GameConstants {

    /**
     * Prevents instantiation of this class.
     */
    private GameConstants() {
    }

    /**
     * Contains the default game settings.
     */
    public static final class Defaults {

        private Defaults() {
        }

        public static final String GAME_TITLE = "Somewhere Along the Way";
        public static final String PLAYER_NAME = "Traveler";
        public static final int INVENTORY_CAPACITY = 2;
    }

    /**
     * Provides access to general text constants.
     */
    public static final class Text extends TextConstants {
        private Text() {
        }
    }

    /**
     * Provides access to assessment-related constants.
     */
    public static final class Assessment extends AssessmentConstants {
        private Assessment() {
        }
    }

    /**
     * Provides access to report-related constants.
     */
    public static final class Report extends ReportConstants {
        private Report() {
        }
    }

    /**
     * Provides access to command-related constants.
     */
    public static final class Commands extends CommandConstants {
        private Commands() {
        }
    }

    /**
     * Provides access to message constants.
     */
    public static final class Messages extends MessageConstants {
        private Messages() {
        }
    }

    /**
     * Provides access to resource-related constants.
     */
    public static final class Resources extends ResourceConstants {
        private Resources() {
        }
    }

    /**
     * Contains constants used for the player's journal.
     */
    public static final class Journal extends JournalConstants {
        private Journal() {
        }
    }
}