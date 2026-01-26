package ru.otus.homework.chain_of_responsibility;

import ru.otus.homework.chain_of_responsibility.model.GameItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NeighborhoodManager {

    // Хранилище: СистемаID -> КодЯчейки -> СписокОбъектов
    private final Map<String, Map<String, List<GameItem>>> systems = new HashMap<>();

    // Хранилище: ОбъектID -> СистемаID -> ПоследнийКодЯчейки
    private final Map<String, Map<String, String>> objectLastPositions = new HashMap<>();

    public List<GameItem> updateAndGetNeighbors(String systemId, String cellKey, GameItem obj) {
        systems.putIfAbsent(systemId, new HashMap<>());
        Map<String, List<GameItem>> currentSystem = systems.get(systemId);

        objectLastPositions.putIfAbsent(obj.getId(), new HashMap<>());
        String oldCellKey = objectLastPositions.get(obj.getId()).get(systemId);

        if (!cellKey.equals(oldCellKey)) {
            if (oldCellKey != null) {
                System.out.println("Удаляем объект " + obj.getId() + " из окрестности " + systemId + " с бывшими координатами " + oldCellKey);
                currentSystem.getOrDefault(oldCellKey, new ArrayList<>()).remove(obj);
            }
            currentSystem.putIfAbsent(cellKey, new ArrayList<>());
            currentSystem.get(cellKey).add(obj);
            objectLastPositions.get(obj.getId()).put(systemId, cellKey);
        }

        return currentSystem.getOrDefault(cellKey, new ArrayList<>());
    }
}
