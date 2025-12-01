package com.javarush.island.mushanov.services;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.GameMap;
import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.entity.animals.Animal;
import com.javarush.island.mushanov.util.RandomUtil;
import java.util.*;
import java.util.concurrent.*;


public class AnimalLifecycleService {
    private final GameMap gameMap;
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    public AnimalLifecycleService(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public void processAllAnimals() {
        // Шаг 1: Проходим по всем ячейкам и выполняем действия животных
        List<Future<?>> futures = new ArrayList<>();

        for (int row = 0; row < gameMap.getRows(); row++) {
            for (int col = 0; col < gameMap.getCols(); col++) {
                final int r = row;
                final int c = col;
                futures.add(executor.submit(() -> processCell(r, c)));
            }
        }

        // Ждем завершения всех задач
        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Шаг 2: После всех действий перемещаем животных между ячейками
        moveAnimals();
    }

    private void processCell(int row, int col) {
        Cell cell = gameMap.getCell(row, col);
        List<Animal> animals = new ArrayList<>(cell.getAnimals()); // Копируем список для безопасности
        List<Animal> toRemove = new ArrayList<>();

        for (Animal animal : animals) {
            if (!animal.isAlive()) {
                toRemove.add(animal);
                continue;
            }

            // 1. Животное ест
            animal.eat(cell);

            // 2. Животное размножается
            animal.reproduce(cell);

            // 3. Животное стареет
            animal.incrementAge();

            // 4. Проверка на смерть от голода
            if (animal.isHungry() && RandomUtil.getChance(SimulationConfig.STARVATION_PROBABILITY)) {
                toRemove.add(animal);
            }

            // 5. Проверка на смерть от старости
            if (!animal.isAlive()) {
                toRemove.add(animal);
            }
        }

        // Удаляем мертвых животных
        for (Animal animal : toRemove) {
            cell.removeAnimal(animal);
        }
    }

    private void moveAnimals() {
        // Собираем всех животных со всех ячеек
        List<Animal> allAnimals = new ArrayList<>();
        for (int row = 0; row < gameMap.getRows(); row++) {
            for (int col = 0; col < gameMap.getCols(); col++) {
                Cell cell = gameMap.getCell(row, col);
                allAnimals.addAll(cell.getAnimals());
            }
        }

        // Перемещаем каждого животного
        for (Animal animal : allAnimals) {
            if (!animal.isAlive()) continue;

            int oldRow = animal.getRow();
            int oldCol = animal.getCol();

            // Животное движется
            Cell currentCell = gameMap.getCell(oldRow, oldCol);
            if (currentCell != null) {
                animal.move(currentCell);
            }

            int newRow = animal.getRow();
            int newCol = animal.getCol();

            // Если позиция изменилась, перемещаем животное в новую ячейку
            if (oldRow != newRow || oldCol != newCol) {
                Cell oldCell = gameMap.getCell(oldRow, oldCol);
                Cell newCell = gameMap.getCell(newRow, newCol);

                if (oldCell != null && newCell != null) {
                    oldCell.removeAnimal(animal);
                    newCell.addAnimal(animal);
                }
            }
        }
    }
}