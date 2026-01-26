package ru.otus.homework.chain_of_responsibility.command;

import ru.otus.homework.chain_of_responsibility.CollisionHandler;
import ru.otus.homework.chain_of_responsibility.model.GameItem;

import java.util.ArrayList;
import java.util.List;

public class ProcessCollisionChainCommand implements Command {

    private final GameItem movingObject;
    private final CollisionHandler chainHead;
    private Command lastMacroCommand;

    public ProcessCollisionChainCommand(GameItem movingObject, CollisionHandler chainHead) {
        this.movingObject = movingObject;
        this.chainHead = chainHead;
    }

    @Override
    public void execute() {
        List<Command> collisionCommands = new ArrayList<>();
        chainHead.handle(movingObject, collisionCommands);
        this.lastMacroCommand = new MacroCommand(collisionCommands);
        this.lastMacroCommand.execute();
    }

    public Command getLastMacroCommand() {
        return lastMacroCommand;
    }
}
