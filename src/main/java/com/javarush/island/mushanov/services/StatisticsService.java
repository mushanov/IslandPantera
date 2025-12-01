package com.javarush.island.mushanov.services;

import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.entity.GameMap;
import com.javarush.island.mushanov.entity.animals.Animal;

import java.util.HashMap;
import java.util.Map;

public class StatisticsService {
    private final GameMap gameMap;

    public StatisticsService(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public void printStatistics() {
        Map<String, Integer> animalCount = new HashMap<>();
        int totalAnimals = 0;
        int totalPlants = 0;

        for (int row = 0; row < gameMap.getRows(); row++) {
            for (int col = 0; col < gameMap.getCols(); col++) {
                Cell cell = gameMap.getCell(row, col);

                for (Animal animal : cell.getAnimals()) {
                    if (animal.isAlive()) {
                        String name = animal.getName();
                        animalCount.put(name, animalCount.getOrDefault(name, 0) + 1);
                        totalAnimals++;
                    }
                }

                totalPlants += cell.getPlantCount();
            }
        }

        // Вывод статистики
        System.out.println("📊 Statistics:");
        System.out.println("  Animals: " + totalAnimals);
        System.out.println("  Plants: " + totalPlants);

        System.out.println("  Breakdown:");
        animalCount.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .forEach(e -> System.out.println("    " + e.getKey() + ": " + e.getValue() + " " + getIconForAnimal(e.getKey())));
    }

    public void printFinalStatistics() {
        printStatistics();
    }

    private String getIconForAnimal(String name) {
        return switch (name.toLowerCase()) {
            case "wolf" -> "🐺";
            case "boa" -> "🐍";
            case "fox" -> "🦊";
            case "bear" -> "🐻";
            case "eagle" -> "🦅";
            case "horse" -> "🐎";
            case "deer" -> "🦌";
            case "rabbit" -> "🐇";
            case "mouse" -> "🐁";
            case "goat" -> "🐐";
            case "sheep" -> "🐑";
            case "boar" -> "🐗";
            case "buffalo" -> "🐃";
            case "duck" -> "🦆";
            case "caterpillar" -> "🐛";
            default -> "?";
        };
    }
}

