package com.javarush.island.mushanov.api;

import com.javarush.island.mushanov.entity.Cell;

public interface AnimalAction {
    void eat(Cell cell);
    void move(Cell currentCell);
    void reproduce(Cell cell);
    void die();
    boolean isAlive();
}

