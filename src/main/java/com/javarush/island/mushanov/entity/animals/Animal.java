package com.javarush.island.mushanov.entity.animals;

import com.javarush.island.mushanov.api.AnimalAction;
import com.javarush.island.mushanov.api.Organism;
import com.javarush.island.mushanov.entity.Cell;
import com.javarush.island.mushanov.util.RandomUtil;

public abstract class Animal implements Organism, AnimalAction {
    protected String name;
    protected String icon;
    protected double weight;
    protected double maxWeight;
    protected double maxFood;
    protected int maxSpeed;
    protected int maxCountInCell;
    protected int lifespan;
    protected int age = 0;
    protected boolean alive = true;
    protected int ticksSinceLastFood = 0;
    protected int row;
    protected int col;

    public Animal(String name, String icon, double maxWeight, double maxFood, int maxSpeed, int maxCountInCell, int lifespan) {
        this.name = name;
        this.icon = icon;
        this.maxWeight = maxWeight;
        this.maxFood = maxFood;
        this.maxSpeed = maxSpeed;
        this.maxCountInCell = maxCountInCell;
        this.lifespan = lifespan;
        this.weight = RandomUtil.nextDouble(maxWeight * 0.5, maxWeight);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getIcon() {
        return icon;
    }

    @Override
    public double getWeight() {
        return weight;
    }

    @Override
    public void setWeight(double weight) {
        this.weight = Math.min(weight, maxWeight);
    }

    @Override
    public int getMaxSpeed() {
        return maxSpeed;
    }

    @Override
    public double getMaxFood() {
        return maxFood;
    }

    @Override
    public double getMaxWeight() {
        return maxWeight;
    }

    @Override
    public int getMaxCountInCell() {
        return maxCountInCell;
    }

    @Override
    public int getLifespan() {
        return lifespan;
    }

    @Override
    public void eat(Cell cell) {
        // Переопределяется в подклассах
    }

    @Override
    public void move(Cell currentCell) {
        // Реализация движения в подклассах (для Predator и Herbivore)
    }

    @Override
    public void reproduce(Cell cell) {
        // Переопределяется в подклассах
    }

    @Override
    public void die() {
        alive = false;
    }

    @Override
    public boolean isAlive() {
        return alive && age < lifespan;
    }

    public void incrementAge() {
        age++;
        ticksSinceLastFood++;
    }

    public void recordFoodConsumption() {
        ticksSinceLastFood = 0;
    }

    public int getTicksSinceLastFood() {
        return ticksSinceLastFood;
    }

    public int getAge() {
        return age;
    }

    public boolean canReproduceWithOther(Animal other) {
        return this.getClass() == other.getClass() &&
                this.weight > this.maxWeight * 0.5 &&
                other.weight > other.maxWeight * 0.5;
    }

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isHungry() {
        return ticksSinceLastFood > 3;
    }
}