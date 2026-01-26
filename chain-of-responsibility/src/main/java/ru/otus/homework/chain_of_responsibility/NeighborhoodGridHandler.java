package ru.otus.homework.chain_of_responsibility;

import ru.otus.homework.chain_of_responsibility.command.CheckCollisionCommand;
import ru.otus.homework.chain_of_responsibility.command.Command;
import ru.otus.homework.chain_of_responsibility.model.GameItem;

import java.util.List;

public class NeighborhoodGridHandler extends CollisionHandler {

    private final String systemId;
    private final int cellSize;
    private final int offsetX;
    private final int offsetY;
    private final NeighborhoodManager manager;

    public NeighborhoodGridHandler(String systemId,
                                   int cellSize,
                                   int offsetX,
                                   int offsetY,
                                   NeighborhoodManager manager) {
        this.systemId = systemId;
        this.cellSize = cellSize;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.manager = manager;
    }

    @Override
    public void handle(GameItem obj, List<Command> accumulator) {
        // 1. Определяем окрестность (ячейку)
        int cellX = Math.floorDiv(obj.getPosition().x() - offsetX, cellSize);
        int cellY = Math.floorDiv(obj.getPosition().y() - offsetY, cellSize);
        String cellKey = cellX + ":" + cellY;

        // 2. Обновляем списки (удаление из старой, добавление в новую)
        List<GameItem> neighbors = manager.updateAndGetNeighbors(systemId, cellKey, obj);

        // 3. Создаем команды проверки коллизий для всех объектов в этой ячейке
        for (GameItem neighbor : neighbors) {
            if (neighbor != obj) {
                accumulator.add(new CheckCollisionCommand(obj, neighbor));
            }
        }

        // Передаем следующей системе в цепочке (для работы с несколькими смещенными сетками)
        passNext(obj, accumulator);
    }
}
