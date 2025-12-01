package com.javarush.island.mushanov.entity.animals.herbivores;

import com.javarush.island.mushanov.entity.animals.Herbivore;
import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.util.RandomUtil;
import com.javarush.island.mushanov.entity.animals.Animal;
import java.util.List;

public class Duck extends Herbivore {
    public Duck() {
        super("Duck", "🦆", 1, 0.15, 4, 200, 1000);
    }

    @Override
    public void eat(Cell cell) {
        if (!isAlive()) return;

        // Утка приоритетно ест гусениц, потом растения
        double foodNeeded = maxFood - (maxWeight - weight);

        // Сначала ищем гусениц
        List<Animal> animals = cell.getAnimals();
        for (Animal prey : animals) {
            if (prey != this && prey.getClass().getSimpleName().equals("Caterpillar") && prey.isAlive()) {
                if (RandomUtil.getChance(90)) {
                    double foodGain = Math.min(prey.getWeight(), foodNeeded);
                    weight += foodGain;
                    foodNeeded -= foodGain;
                    prey.die();
                    cell.removeAnimal(prey);
                    recordFoodConsumption();
                    if (foodNeeded <= 0) return;
                }
            }
        }

        // Если остался голод, едим растения
        if (foodNeeded > 0) {
            super.eat(cell);
        }
    }
}

