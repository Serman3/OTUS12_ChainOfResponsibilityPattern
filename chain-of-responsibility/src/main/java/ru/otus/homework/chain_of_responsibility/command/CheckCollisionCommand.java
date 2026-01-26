package ru.otus.homework.chain_of_responsibility.command;

import ru.otus.homework.chain_of_responsibility.model.GameItem;

public class CheckCollisionCommand implements Command {

    private final GameItem obj1;
    private final GameItem obj2;

    public CheckCollisionCommand(GameItem obj1, GameItem obj2) {
        this.obj1 = obj1;
        this.obj2 = obj2;
    }

    @Override
    public void execute() {
        System.out.println("Проверка коллизий между объектами: " + obj1.getId() + " и " + obj2.getId());
    }
}
