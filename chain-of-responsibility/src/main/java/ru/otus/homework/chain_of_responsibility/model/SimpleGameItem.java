package ru.otus.homework.chain_of_responsibility.model;

public class SimpleGameItem implements GameItem {

    private final String id;
    private final Vector pos;

    public SimpleGameItem(String id, Vector pos) {
        this.id = id;
        this.pos = pos;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public Vector getPosition() {
        return pos;
    }
}
