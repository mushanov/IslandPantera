package com.javarush.island.mushanov.entity.animals.predators;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.animals.Predator;

public class Bear extends Predator {
    public Bear() {
        super("Bear", "🐻", 500, 80, 2, 5, 1000);
    }

    @Override
    protected int getMyIndex() {
        return SimulationConfig.BEAR_INDEX;
    }
}

