package com.javarush.island.mushanov.entity.animals.predators;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.animals.Predator;

public class Wolf extends Predator {
    public Wolf() {
        super("Wolf", "🐺", 50, 8, 3, 30, 1000);
    }

    @Override
    protected int getMyIndex() {
        return SimulationConfig.WOLF_INDEX;
    }
}
