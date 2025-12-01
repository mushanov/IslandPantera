package com.javarush.island.mushanov.view;

import com.javarush.island.mushanov.entity.GameMap;
import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.entity.animals.Animal;


/**
 * Визуализация острова в консоль с поддержкой масштабирования
 */
public class ConsoleView {
    private final GameMap gameMap;
    private int displayRows = 20;    // Размер отображения: строки
    private int displayCols = 100;   // Размер отображения: колонки
    private int scaleRow = 1;        // Масштаб по строкам
    private int scaleCol = 1;        // Масштаб по колонкам

    public ConsoleView(GameMap gameMap) {
        this.gameMap = gameMap;
        recalculateScale();
    }

    /**
     * Задать размер отображаемой карты (в символах)
     */
    public void setDisplaySize(int rows, int cols) {
        this.displayRows = rows;
        this.displayCols = cols;
        recalculateScale();
    }

    /**
     * Пересчитать масштаб на основе реального размера и желаемого отображения
     */
    private void recalculateScale() {
        this.scaleRow = Math.max(1, gameMap.getRows() / displayRows);
        this.scaleCol = Math.max(1, gameMap.getCols() / displayCols);
    }

    /**
     * Полная карта с иконками животных
     */
    public void displayIsland() {
        System.out.println("\n🗺️  ISLAND MAP:\n");
        printMapRows();
        System.out.println();
    }

    /**
     * Уменьшенная версия карты
     */
    public void displayIslandScaled() {
        System.out.println("\n🗺️  ISLAND MAP (Scaled " + displayRows + "x" + displayCols + "):\n");
        printScaledMapRows();
        System.out.println();
    }

    /**
     * Компактная карта (█ = животные, . = пусто)
     */
    public void displayIslandCompact() {
        System.out.println("\n┌" + "─".repeat(displayCols) + "┐");
        for (int displayRow = 0; displayRow < displayRows; displayRow++) {
            System.out.print("│");
            for (int displayCol = 0; displayCol < displayCols; displayCol++) {
                int realRow = displayRow * scaleRow;
                int realCol = displayCol * scaleCol;
                Cell cell = gameMap.getCell(realRow, realCol);
                System.out.print(cell.getAnimals().isEmpty() ? "." : "█");
            }
            System.out.println("│");
        }
        System.out.println("└" + "─".repeat(displayCols) + "┘");
    }

    /**
     * Строки полной карты
     */
    private void printMapRows() {
        for (int row = 0; row < gameMap.getRows(); row++) {
            for (int col = 0; col < gameMap.getCols(); col++) {
                Cell cell = gameMap.getCell(row, col);
                System.out.print(getCellDisplay(cell));
            }
            System.out.println();
        }
    }

    /**
     * Строки уменьшенной карты
     */
    private void printScaledMapRows() {
        for (int displayRow = 0; displayRow < displayRows; displayRow++) {
            int realRow = displayRow * scaleRow;

            for (int displayCol = 0; displayCol < displayCols; displayCol++) {
                int realCol = displayCol * scaleCol;
                Cell cell = gameMap.getCell(realRow, realCol);
                System.out.print(getCellDisplay(cell));
            }
            System.out.println();
        }
    }

    /**
     * Получить символ для отображения ячейки
     */
    private String getCellDisplay(Cell cell) {
        if (!cell.getAnimals().isEmpty()) {
            Animal animal = cell.getAnimals().get(0);
            return animal.getIcon();
        }

        if (!cell.getPlants().isEmpty()) {
            return "🌱";
        }

        return ".";
    }

    /**
     * Получить информацию о текущих настройках
     */
    public String getDisplayInfo() {
        return String.format("Display: %dx%d | Scale: %dx%d | Real Map: %dx%d",
                displayRows, displayCols, scaleRow, scaleCol,
                gameMap.getRows(), gameMap.getCols());
    }
}