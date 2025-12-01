package com.javarush.island.mushanov.entity;

import com.javarush.island.mushanov.config.SimulationConfig;
import java.util.*;

public class GameMap {
    private final Cell[][] cells;

    public GameMap() {
        this.cells = new Cell[SimulationConfig.ISLAND_ROWS][SimulationConfig.ISLAND_COLS];
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                cells[i][j] = new Cell();
            }
        }
    }

    public Cell getCell(int row, int col) {
        if (isValidPosition(row, col)) {
            return cells[row][col];
        }
        return null;
    }

    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < cells.length && col >= 0 && col < cells[0].length;
    }

    public static boolean isValidPositionStatic(int row, int col) {
        return row >= 0 && row < SimulationConfig.ISLAND_ROWS && col >= 0 && col < SimulationConfig.ISLAND_COLS;
    }

    public int getRows() {
        return cells.length;
    }

    public int getCols() {
        return cells[0].length;
    }

    public Cell[][] getCells() {
        return cells;
    }

    public List<Cell> getAdjacentCells(int row, int col) {
        List<Cell> adjacent = new ArrayList<>();
        int[][] directions = {
                {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };
        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            if (isValidPosition(newRow, newCol)) {
                adjacent.add(cells[newRow][newCol]);
            }
        }
        return adjacent;
    }

    public Cell getCellByPosition(int row, int col) {
        if (isValidPosition(row, col)) {
            return cells[row][col];
        }
        return null;
    }
}