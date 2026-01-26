package ru.otus.homework.chain_of_responsibility.command;

import java.util.List;

public class MacroCommand implements Command {

    private final List<Command> commandList;

    public MacroCommand(List<Command> commandList) {
        this.commandList = commandList;
    }

    @Override
    public void execute() {
        commandList.forEach(Command::execute);
    }
}
