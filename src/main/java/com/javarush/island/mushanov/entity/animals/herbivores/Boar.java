package com.javarush.island.mushanov.entity.animals.herbivores;

import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.entity.animals.Animal;
import com.javarush.island.mushanov.entity.animals.Herbivore;
import com.javarush.island.mushanov.util.RandomUtil;
import java.util.List;


public class Boar extends Herbivore {
    public Boar() {
        super("Boar", "🐗", 400, 50, 2, 50, 1000);
    }

    @Override
    public void eat(Cell cell) {
        if (!isAlive()) return;

        // Кабан приоритетно ест мышей и гусениц, потом растения
        double foodNeeded = maxFood - (maxWeight - weight);

        List<Animal> animals = cell.getAnimals();

        // Сначала ищем мышей
        for (Animal prey : animals) {
            if (prey != this && prey.getClass().getSimpleName().equals("Mouse") && prey.isAlive()) {
                if (RandomUtil.getChance(50)) {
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

        // Потом ищем гусениц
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