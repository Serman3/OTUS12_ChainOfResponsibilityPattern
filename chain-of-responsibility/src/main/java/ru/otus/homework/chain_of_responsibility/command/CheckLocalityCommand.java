package ru.otus.homework.chain_of_responsibility.command;

import ru.otus.homework.chain_of_responsibility.model.GameItem;
import ru.otus.homework.chain_of_responsibility.model.Locality;

import java.util.List;

public class CheckLocalityCommand implements Command {

    private final GameItem gameItem;
    private final List<Locality> localityList;

    public CheckLocalityCommand(GameItem gameItem, List<Locality> localityList) {
        this.gameItem = gameItem;
        this.localityList = localityList;
    }

    @Override
    public void execute() {
        List<Locality> localitiesForContainsGameItem = localityList
                .stream()
                .filter(l -> l.getGameItem().contains(gameItem))
                .toList();
    }
}
