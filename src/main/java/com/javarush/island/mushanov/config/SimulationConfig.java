package com.javarush.island.mushanov.config;

public class SimulationConfig {
    // Размер острова
    public static final int ISLAND_ROWS = 20;
    public static final int ISLAND_COLS = 100;

    // Время симуляции (можно менять без пересборки)
    public static int TICK_PERIOD_MS = 500;              // Период такта в мс (100-2000)
    public static int SIMULATION_DURATION_TICKS = 1000;   // Количество тактов

    // Вероятности
    public static final int PLANT_GROW_PROBABILITY = 50;
    public static final int STARVATION_PROBABILITY = 5;

    // Таблица вероятностей поедания (кто ест кого)
    // Порядок: Wolf, Boa, Fox, Bear, Eagle, Horse, Deer, Rabbit, Mouse, Goat, Sheep, Boar, Buffalo, Duck, Caterpillar, Plant
    public static final int[][] EATING_PROBABILITY = {
            {0, 0, 0, 0, 0, 15, 20, 60, 80, 60, 70, 20, 10, 40, 0, 0},       // Wolf
            {0, 0, 0, 0, 0, 0, 0, 30, 50, 0, 0, 0, 0, 0, 0, 0},              // Boa
            {0, 0, 0, 0, 0, 0, 0, 70, 90, 0, 0, 0, 0, 60, 40, 0},            // Fox
            {0, 0, 0, 0, 0, 50, 80, 80, 90, 70, 70, 50, 30, 10, 0, 0},       // Bear
            {0, 0, 0, 0, 0, 0, 0, 90, 90, 0, 0, 0, 0, 80, 0, 0},             // Eagle
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},              // Horse
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},              // Deer
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},              // Rabbit
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 90, 100},             // Mouse
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},              // Goat
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},              // Sheep
            {0, 0, 0, 0, 0, 0, 0, 0, 50, 0, 0, 0, 0, 0, 90, 100},            // Boar
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},              // Buffalo
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 90, 100},             // Duck
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},              // Caterpillar
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},                // Plant
    };

    // Индексы для животных в таблице
    public static final int WOLF_INDEX = 0;
    public static final int BOA_INDEX = 1;
    public static final int FOX_INDEX = 2;
    public static final int BEAR_INDEX = 3;
    public static final int EAGLE_INDEX = 4;
    public static final int HORSE_INDEX = 5;
    public static final int DEER_INDEX = 6;
    public static final int RABBIT_INDEX = 7;
    public static final int MOUSE_INDEX = 8;
    public static final int GOAT_INDEX = 9;
    public static final int SHEEP_INDEX = 10;
    public static final int BOAR_INDEX = 11;
    public static final int BUFFALO_INDEX = 12;
    public static final int DUCK_INDEX = 13;
    public static final int CATERPILLAR_INDEX = 14;
    public static final int PLANT_INDEX = 15;

    // Методы для изменения настроек во время выполнения
    public static void setTickSpeed(int milliseconds) {
        TICK_PERIOD_MS = Math.max(50, Math.min(5000, milliseconds)); // Min 50ms, Max 5000ms
    }

    public static void setSimulationDuration(int ticks) {
        SIMULATION_DURATION_TICKS = Math.max(10, ticks); // Min 10 тактов
    }
}