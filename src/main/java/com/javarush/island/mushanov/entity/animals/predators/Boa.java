package com.javarush.island.mushanov.entity.animals.predators;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.animals.Predator;

public class Boa extends Predator {
    public Boa() {
        super("Boa", "🐍", 15, 3, 1, 30, 1000);
    }

    @Override
    protected int getMyIndex() {
        return SimulationConfig.BOA_INDEX;
    }
}
