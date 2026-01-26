package ru.otus.homework.chain_of_responsibility;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import ru.otus.homework.chain_of_responsibility.command.ProcessCollisionChainCommand;
import ru.otus.homework.chain_of_responsibility.model.GameItem;
import ru.otus.homework.chain_of_responsibility.model.SimpleGameItem;
import ru.otus.homework.chain_of_responsibility.model.Vector;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class CollisionTest {

    @Test
    void testChainOfResponsibilityAndMultipleSystems() {
        NeighborhoodManager manager = new NeighborhoodManager();

        CollisionHandler system1 = new NeighborhoodGridHandler("System1", 100, 0, 0, manager);
        CollisionHandler system2 = new NeighborhoodGridHandler("System2", 100, 50, 50, manager);

        system1.setNext(system2);

        GameItem obj1 = new SimpleGameItem("Hero", new Vector(10, 10));
        GameItem obj2 = new SimpleGameItem("Enemy", new Vector(20, 20));

        manager.updateAndGetNeighbors("System1", "0:0", obj2);
        manager.updateAndGetNeighbors("System2", "-1:-1", obj2);

        ProcessCollisionChainCommand processCmd = new ProcessCollisionChainCommand(obj1, system1);
        processCmd.execute();

        assertNotNull(processCmd.getLastMacroCommand());
    }

}
