package com.javarush.island.mushanov.api;

public interface Organism {
    String getName();
    String getIcon();
    double getWeight();
    void setWeight(double weight);
    int getMaxSpeed();
    double getMaxFood();
    double getMaxWeight();
    int getMaxCountInCell();
    int getLifespan(); // В тактах
}

