package com.javarush.island.mushanov.entity.animals;

import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.entity.GameMap;
import com.javarush.island.mushanov.entity.plants.Plant;
import com.javarush.island.mushanov.util.RandomUtil;

import java.util.List;

public abstract class Herbivore extends Animal {

    public Herbivore(String name, String icon, double maxWeight, double maxFood, int maxSpeed, int maxCountInCell, int lifespan) {
        super(name, icon, maxWeight, maxFood, maxSpeed, maxCountInCell, lifespan);
    }

    @Override
    public void eat(Cell cell) {
        if (!isAlive()) return;

        List<Plant> plants = cell.getPlants();
        double foodNeeded = maxFood - (maxWeight - weight);

        for (Plant plant : plants) {
            if (foodNeeded <= 0) break;

            double foodGain = Math.min(plant.getWeight(), foodNeeded);
            weight += foodGain;
            foodNeeded -= foodGain;
            plant.consume(foodGain);
            recordFoodConsumption();

            if (plant.getWeight() <= 0) {
                cell.removePlant(plant);
            }
        }
    }

    @Override
    public void move(Cell currentCell) {
        if (!isAlive() || maxSpeed == 0) return;

        // Движемся случайно на 1 клетку в сторону соседней ячейки
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int[] direction = directions[RandomUtil.nextInt(directions.length)];

        int newRow = row + direction[0];
        int newCol = col + direction[1];

        // Проверяем, что новая позиция в пределах острова
        if (GameMap.isValidPositionStatic(newRow, newCol)) {
            row = newRow;
            col = newCol;
        }
    }

    @Override
    public void reproduce(Cell cell) {
        if (!isAlive() || weight < maxWeight * 0.7) return; // Уменьшили порог обратно на 0.7

        // Размножение травоядных: 30% вероятность
        if (!RandomUtil.getChance(30)) return;

        List<Animal> animals = cell.getAnimals();
        for (Animal other : animals) {
            if (other != this && other.getClass() == this.getClass() && canReproduceWithOther(other)) {
                Animal baby = createBaby();
                if (baby != null) {
                    baby.setPosition(row, col);
                    cell.addAnimal(baby);
                    weight -= maxWeight * 0.1; // Вернули затраты на 0.1
                    other.setWeight(other.getWeight() - maxWeight * 0.1);
                    return;
                }
            }
        }
    }

    protected Animal createBaby() {
        try {
            return this.getClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            return null;
        }
    }
}