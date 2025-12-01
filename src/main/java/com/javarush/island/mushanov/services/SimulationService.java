package com.javarush.island.mushanov.services;

import com.javarush.island.mushanov.config.SimulationConfig;
import com.javarush.island.mushanov.entity.GameMap;
import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.entity.animals.Animal;
import com.javarush.island.mushanov.entity.plants.Plant;
import com.javarush.island.mushanov.util.RandomUtil;
import com.javarush.island.mushanov.util.AnimalFactory;
import com.javarush.island.mushanov.view.ConsoleView;
import java.util.*;
import java.util.concurrent.*;


public class SimulationService {
    private final GameMap gameMap;
    private final ScheduledExecutorService scheduler;
    private final StatisticsService statisticsService;
    private final AnimalLifecycleService animalLifecycleService;
    private final PlantGrowthService plantGrowthService;
    private final ConsoleView consoleView;
    private int tick = 0;
    private boolean showMap = false;

    public SimulationService(GameMap gameMap) {
        this.gameMap = gameMap;
        this.scheduler = Executors.newScheduledThreadPool(3);
        this.statisticsService = new StatisticsService(gameMap);
        this.animalLifecycleService = new AnimalLifecycleService(gameMap);
        this.plantGrowthService = new PlantGrowthService(gameMap);
        this.consoleView = new ConsoleView(gameMap);
        // По умолчанию: масштабированный вывод 20x100 (если нужна мини-карта, можно изменить)
        consoleView.setDisplaySize(20, 100);
        initializeIsland();
    }

    private void initializeIsland() {
        System.out.println("🏝️  Initializing Island...");

        Map<String, Integer> animalDistribution = new HashMap<>();

        animalDistribution.put("horse", 3);
        animalDistribution.put("deer", 3);
        animalDistribution.put("rabbit", 2);
        animalDistribution.put("mouse", 2);
        animalDistribution.put("goat", 2);
        animalDistribution.put("sheep", 2);
        animalDistribution.put("boar", 2);
        animalDistribution.put("buffalo", 2);
        animalDistribution.put("duck", 2);
        animalDistribution.put("caterpillar", 3);

        animalDistribution.put("wolf", 1);
        animalDistribution.put("boa", 1);
        animalDistribution.put("fox", 1);
        animalDistribution.put("bear", 1);
        animalDistribution.put("eagle", 1);

        for (int row = 0; row < gameMap.getRows(); row++) {
            for (int col = 0; col < gameMap.getCols(); col++) {
                Cell cell = gameMap.getCell(row, col);

                for (Map.Entry<String, Integer> entry : animalDistribution.entrySet()) {
                    String type = entry.getKey();
                    int count = entry.getValue();

                    for (int i = 0; i < count; i++) {
                        Animal animal = AnimalFactory.createAnimal(type);
                        animal.setPosition(row, col);
                        cell.addAnimal(animal);
                    }
                }

                int plantCount = RandomUtil.nextInt(3, 8);
                for (int i = 0; i < plantCount; i++) {
                    cell.addPlant(new Plant());
                }
            }
        }

        System.out.println("✅ Island initialized!");
    }

    public void start() {
        System.out.println("🏝️  Island Simulation Started!");
        System.out.println("📐 " + consoleView.getDisplayInfo());
        System.out.println("════════════════════════════════════════════════════════════════════════════════════════════════════\n");

        scheduler.scheduleAtFixedRate(
                () -> {
                    tick++;
                    animalLifecycleService.processAllAnimals();
                    System.out.println("\n🔄 Tick " + tick);

                    // Выводим карту при showMap=true
                    if (showMap) {
                        consoleView.displayIslandScaled();
                    }

                    statisticsService.printStatistics();
                },
                0,
                SimulationConfig.TICK_PERIOD_MS,
                TimeUnit.MILLISECONDS
        );

        scheduler.scheduleAtFixedRate(
                plantGrowthService::growPlants,
                SimulationConfig.TICK_PERIOD_MS,
                SimulationConfig.TICK_PERIOD_MS,
                TimeUnit.MILLISECONDS
        );

        scheduler.schedule(
                this::stop,
                SimulationConfig.SIMULATION_DURATION_TICKS * SimulationConfig.TICK_PERIOD_MS,
                TimeUnit.MILLISECONDS
        );
    }

    public void stop() {
        System.out.println("\n" + "════════════════════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("🏁 Simulation Ended!");
        statisticsService.printFinalStatistics();
        scheduler.shutdownNow();
    }

    public void setShowMap(boolean show) {
        this.showMap = show;
    }

    /**
     * Задать размер отображаемой карты
     */
    public void setDisplayMapSize(int rows, int cols) {
        consoleView.setDisplaySize(rows, cols);
    }

    public void displayMapNow() {
        consoleView.displayIslandScaled();
    }

    public void displayMapCompact() {
        consoleView.displayIslandCompact();
    }
}