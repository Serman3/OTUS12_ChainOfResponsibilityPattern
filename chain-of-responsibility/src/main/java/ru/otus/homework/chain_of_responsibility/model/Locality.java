package ru.otus.homework.chain_of_responsibility.model;

import java.time.LocalDateTime;
import java.util.List;

public interface Locality {

    List<GameItem> getGameItem();

    LocalDateTime getUpdatedDate();
}
