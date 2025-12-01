package com.javarush.island.mushanov.exception;

/**
 * Исключение для ошибок в симуляции
 */
public class SimulationException extends Exception {
    public SimulationException(String message) {
        super(message);
    }

    public SimulationException(String message, Throwable cause) {
        super(message, cause);
    }
}
