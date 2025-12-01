package com.javarush.island.mushanov.services;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.GameMap;
import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.entity.plants.Plant;
import com.javarush.island.mushanov.util.RandomUtil;

public class PlantGrowthService {
    private final GameMap gameMap;

    public PlantGrowthService(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public void growPlants() {
        for (int row = 0; row < gameMap.getRows(); row++) {
            for (int col = 0; col < gameMap.getCols(); col++) {
                Cell cell = gameMap.getCell(row, col);

                // Растения растут с вероятностью
                if (RandomUtil.getChance(SimulationConfig.PLANT_GROW_PROBABILITY)) {
                    cell.addPlant(new Plant());
                }
            }
        }
    }
}
