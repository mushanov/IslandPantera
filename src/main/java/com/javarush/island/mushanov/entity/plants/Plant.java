package com.javarush.island.mushanov.entity.plants;

import com.javarush.island.mushanov.api.Organism;
public class Plant implements Organism {
    private double weight = 1.0;

    @Override
    public String getName() {
        return "Plant";
    }

    @Override
    public String getIcon() {
        return "🌱";
    }

    @Override
    public double getWeight() {
        return weight;
    }

    @Override
    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public int getMaxSpeed() {
        return 0;
    }

    @Override
    public double getMaxFood() {
        return 0;
    }

    @Override
    public double getMaxWeight() {
        return 1;
    }

    @Override
    public int getMaxCountInCell() {
        return 200;
    }

    @Override
    public int getLifespan() {
        return 100000;
    }

    public void consume(double amount) {
        weight = Math.max(0, weight - amount);
    }
}
