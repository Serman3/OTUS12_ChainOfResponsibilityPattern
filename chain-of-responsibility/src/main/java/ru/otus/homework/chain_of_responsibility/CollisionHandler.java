package ru.otus.homework.chain_of_responsibility;

import ru.otus.homework.chain_of_responsibility.command.Command;
import ru.otus.homework.chain_of_responsibility.model.GameItem;

import java.util.List;

public abstract class CollisionHandler {

    protected CollisionHandler next;

    public void setNext(CollisionHandler next) {
        this.next = next;
    }

    public abstract void handle(GameItem obj, List<Command> accumulator);

    protected void passNext(GameItem obj, List<Command> accumulator) {
        if (next != null) {
            next.handle(obj, accumulator);
        }
    }
}
