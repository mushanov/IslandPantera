package com.javarush.island.mushanov.entity.animals.predators;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.animals.Predator;

public class Fox extends Predator {
    public Fox() {
        super("Fox", "🦊", 8, 2, 2, 30, 1000);
    }

    @Override
    protected int getMyIndex() {
        return SimulationConfig.FOX_INDEX;
    }
}
