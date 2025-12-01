package com.javarush.island.mushanov;

import com.javarush.island.mushanov.entity.GameMap;
import com.javarush.island.mushanov.services.SimulationService;
import com.javarush.island.mushanov.config.SimulationConfig;


public class ConsoleRunner {
    public static void main(String[] args) {
        try {
            boolean showMap = false;
            int mapRows = 20;    // Размер карты по строкам
            int mapCols = 100;   // Размер карты по колонкам

            // Опционально: можно менять параметры из аргументов командной строки
            // java ConsoleRunner [ticks] [speed_ms] [show_map] [map_rows] [map_cols]
            // Пример: java ConsoleRunner 100 1000 true 20 50
            if (args.length >= 1) {
                try {
                    int ticks = Integer.parseInt(args[0]);
                    SimulationConfig.setSimulationDuration(ticks);
                } catch (NumberFormatException e) {
                    System.err.println("⚠️  Invalid ticks parameter, using default: " + SimulationConfig.SIMULATION_DURATION_TICKS);
                }
            }

            if (args.length >= 2) {
                try {
                    int speed = Integer.parseInt(args[1]);
                    SimulationConfig.setTickSpeed(speed);
                } catch (NumberFormatException e) {
                    System.err.println("⚠️  Invalid speed parameter, using default: " + SimulationConfig.TICK_PERIOD_MS + "ms");
                }
            }

            if (args.length >= 3) {
                showMap = Boolean.parseBoolean(args[2]);
            }

            if (args.length >= 4) {
                try {
                    mapRows = Integer.parseInt(args[3]);
                } catch (NumberFormatException e) {
                    System.err.println("⚠️  Invalid map rows parameter, using default: " + mapRows);
                }
            }

            if (args.length >= 5) {
                try {
                    mapCols = Integer.parseInt(args[4]);
                } catch (NumberFormatException e) {
                    System.err.println("⚠️  Invalid map cols parameter, using default: " + mapCols);
                }
            }

            System.out.println("🏝️  Starting Island Simulation...");
            System.out.println("⚙️  Config: Ticks=" + SimulationConfig.SIMULATION_DURATION_TICKS +
                    ", Speed=" + SimulationConfig.TICK_PERIOD_MS + "ms" +
                    ", ShowMap=" + showMap +
                    ", MapSize=" + mapRows + "x" + mapCols + "\n");

            GameMap gameMap = new GameMap();
            SimulationService simulation = new SimulationService(gameMap);

            // Задать размер отображаемой карты
            simulation.setDisplayMapSize(mapRows, mapCols);

            // Включить показ карты, если нужно
            if (showMap) {
                simulation.setShowMap(true);
            }

            simulation.start();

            // Держим главный поток живым
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            System.err.println("Simulation interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.err.println("❌ Error starting simulation: " + e.getMessage());
            e.printStackTrace();
        }
    }
}