package com.alongtheway.action;

import com.alongtheway.action.impl.AssistAction;
import com.alongtheway.action.impl.DropAction;
import com.alongtheway.action.impl.ExamineAction;
import com.alongtheway.action.impl.HelpAction;
import com.alongtheway.action.impl.InventoryAction;
import com.alongtheway.action.impl.MoveAction;
import com.alongtheway.action.impl.TakeAction;
import com.alongtheway.action.impl.TalkAction;
import com.alongtheway.action.impl.UseAction;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.parser.Command;

/**
 * Creates actions based on the command entered by the player.
 */
public class ActionFactory {

    /**
     * Narrative content passed to actions that display story responses.
     */
    private final NarrativeContent content;

    /**
     * Creates a factory.
     *
     * @param content the story texts the actions show
     */
    public ActionFactory(NarrativeContent content) {
        this.content = content;
    }

    /**
     * Creates an action for the command's verb.
     *
     * @param command the command to turn into an action
     * @return a new action, or null for a missing or unsupported command
     */
    public Action create(Command command) {

        if (command == null || command.getVerb() == null) {
            return null;
        }

        return switch (command.getVerb()) {
            case MOVE -> new MoveAction(command, content);
            case EXAMINE -> new ExamineAction(command, content);
            case TAKE -> new TakeAction(command, content);
            case DROP -> new DropAction(command);
            case TALK -> new TalkAction(command, content);
            case USE -> new UseAction(command, content);
            case ASSIST -> new AssistAction(command, content);
            case HELP -> hasTarget(command) ? new AssistAction(command, content) : new HelpAction();
            case INVENTORY -> new InventoryAction();
            default -> null;
        };
    }

    /**
     * Checks whether the command has a target.
     *
     * @param command the command to check
     * @return true if the target is not null or blank
     */
    private boolean hasTarget(Command command) {
        return command.getTarget() != null && !command.getTarget().isBlank();
    }
}