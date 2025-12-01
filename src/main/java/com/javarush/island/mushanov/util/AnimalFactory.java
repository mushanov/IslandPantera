package com.javarush.island.mushanov.util;

import com.javarush.island.mushanov.entity.animals.*;
import com.javarush.island.mushanov.entity.animals.herbivores.*;
import com.javarush.island.mushanov.entity.animals.predators.*;

public class AnimalFactory {
    private AnimalFactory() {
    }

    public static Animal createAnimal(String type) {
        return switch (type.toLowerCase()) {
            // Predators
            case "wolf" -> new Wolf();
            case "boa" -> new Boa();
            case "fox" -> new Fox();
            case "bear" -> new Bear();
            case "eagle" -> new Eagle();

            // Herbivores
            case "horse" -> new Horse();
            case "deer" -> new Deer();
            case "rabbit" -> new Rabbit();
            case "mouse" -> new Mouse();
            case "goat" -> new Goat();
            case "sheep" -> new Sheep();
            case "boar" -> new Boar();
            case "buffalo" -> new Buffalo();
            case "duck" -> new Duck();
            case "caterpillar" -> new Caterpillar();

            default -> throw new IllegalArgumentException("Unknown animal type: " + type);
        };
    }

    public static String[] getAllAnimalTypes() {
        return new String[]{
                "wolf", "boa", "fox", "bear", "eagle",
                "horse", "deer", "rabbit", "mouse", "goat",
                "sheep", "boar", "buffalo", "duck", "caterpillar"
        };
    }

    public static int getAnimalIndex(String type) {
        return switch (type.toLowerCase()) {
            case "wolf" -> 0;
            case "boa" -> 1;
            case "fox" -> 2;
            case "bear" -> 3;
            case "eagle" -> 4;
            case "horse" -> 5;
            case "deer" -> 6;
            case "rabbit" -> 7;
            case "mouse" -> 8;
            case "goat" -> 9;
            case "sheep" -> 10;
            case "boar" -> 11;
            case "buffalo" -> 12;
            case "duck" -> 13;
            case "caterpillar" -> 14;
            default -> -1;
        };
    }
}
