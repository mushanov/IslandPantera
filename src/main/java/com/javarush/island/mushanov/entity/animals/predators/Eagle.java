package com.javarush.island.mushanov.entity.animals.predators;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.animals.Predator;

public class Eagle extends Predator {
    public Eagle() {
        super("Eagle", "🦅", 6, 1, 3, 20, 1000);
    }

    @Override
    protected int getMyIndex() {
        return SimulationConfig.EAGLE_INDEX;
    }
}
