package com.javarush.island.mushanov.entity;

import com.javarush.island.mushanov.entity.animals.Animal;
import com.javarush.island.mushanov.entity.plants.Plant;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

public class Cell {
    private final List<Animal> animals = new CopyOnWriteArrayList<>();
    private final List<Plant> plants = new CopyOnWriteArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    public void addAnimal(Animal animal) {
        lock.lock();
        try {
            animals.add(animal);
        } finally {
            lock.unlock();
        }
    }

    public void removeAnimal(Animal animal) {
        animals.remove(animal);
    }

    public void addPlant(Plant plant) {
        lock.lock();
        try {
            plants.add(plant);
        } finally {
            lock.unlock();
        }
    }

    public void removePlant(Plant plant) {
        plants.remove(plant);
    }

    public List<Animal> getAnimals() {
        return new ArrayList<>(animals);
    }

    public List<Plant> getPlants() {
        return new ArrayList<>(plants);
    }

    public int getAnimalCount() {
        return animals.size();
    }

    public int getPlantCount() {
        return plants.size();
    }

    public boolean isEmpty() {
        return animals.isEmpty() && plants.isEmpty();
    }

    public void clear() {
        lock.lock();
        try {
            animals.clear();
            plants.clear();
        } finally {
            lock.unlock();
        }
    }

    public ReentrantLock getLock() {
        return lock;
    }
}
