package com.javarush.island.mushanov.entity.animals;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.util.RandomUtil;

import java.util.List;


public abstract class Predator extends Animal {

    public Predator(String name, String icon, double maxWeight, double maxFood, int maxSpeed, int maxCountInCell, int lifespan) {
        super(name, icon, maxWeight, maxFood, maxSpeed, maxCountInCell, lifespan);
    }

    @Override
    public void eat(Cell cell) {
        if (!isAlive()) return;

        List<Animal> animals = cell.getAnimals();
        int myIndex = getMyIndex();

        double foodNeeded = maxFood - (maxWeight - weight);

        for (Animal prey : animals) {
            if (prey == this || !prey.isAlive()) continue;

            int preyIndex = getAnimalIndex(prey);
            if (preyIndex < 0) continue;

            int probability = com.javarush.island.mushanov.config.SimulationConfig.EATING_PROBABILITY[myIndex][preyIndex];

            if (probability > 0 && RandomUtil.getChance(probability)) {
                double foodGain = Math.min(prey.getWeight(), foodNeeded);
                weight += foodGain;
                foodNeeded -= foodGain;
                prey.die();
                cell.removeAnimal(prey);
                recordFoodConsumption();

                if (foodNeeded <= 0) break;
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
        if (com.javarush.island.mushanov.entity.GameMap.isValidPositionStatic(newRow, newCol)) {
            row = newRow;
            col = newCol;
        }
    }

    @Override
    public void reproduce(Cell cell) {
        if (!isAlive() || weight < maxWeight * 0.7) return; // Вернули порог на 0.7

        // Размножение хищников: 15% вероятность (было 20%)
        if (!RandomUtil.getChance(15)) return;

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

    protected abstract int getMyIndex();
    protected int getAnimalIndex(Animal animal) {
        String type = animal.getClass().getSimpleName().toLowerCase();
        return switch (type) {
            case "wolf" -> SimulationConfig.WOLF_INDEX;
            case "boa" -> SimulationConfig.BOA_INDEX;
            case "fox" -> SimulationConfig.FOX_INDEX;
            case "bear" -> SimulationConfig.BEAR_INDEX;
            case "eagle" -> SimulationConfig.EAGLE_INDEX;
            case "horse" -> SimulationConfig.HORSE_INDEX;
            case "deer" -> SimulationConfig.DEER_INDEX;
            case "rabbit" -> SimulationConfig.RABBIT_INDEX;
            case "mouse" -> SimulationConfig.MOUSE_INDEX;
            case "goat" -> SimulationConfig.GOAT_INDEX;
            case "sheep" -> SimulationConfig.SHEEP_INDEX;
            case "boar" -> SimulationConfig.BOAR_INDEX;
            case "buffalo" -> SimulationConfig.BUFFALO_INDEX;
            case "duck" -> SimulationConfig.DUCK_INDEX;
            case "caterpillar" -> SimulationConfig.CATERPILLAR_INDEX;
            default -> -1;
        };
    }
}