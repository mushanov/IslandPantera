package com.javarush.island.mushanov.util;

import java.util.concurrent.ThreadLocalRandom;

public class RandomUtil {
    private RandomUtil() {
    }

    public static int nextInt(int bound) {
        return ThreadLocalRandom.current().nextInt(bound);
    }

    public static int nextInt(int origin, int bound) {
        return ThreadLocalRandom.current().nextInt(origin, bound);
    }

    public static double nextDouble(double origin, double bound) {
        return ThreadLocalRandom.current().nextDouble(origin, bound);
    }

    public static boolean getChance(int percentage) {
        return nextInt(100) < percentage;
    }
}
