package ru.aston.hometask.task3.strategy;

public class StrategyMain {
    public static void main(String[] args) {
        Computer pc = new Computer();

        pc.setCoolingStrategy(new AirCooling());
        pc.runHeavyTask();

        pc.setCoolingStrategy(new LiquidCooling());
        pc.runHeavyTask();

        pc.setCoolingStrategy(new PassiveCooling());
        pc.runHeavyTask();
    }
}
