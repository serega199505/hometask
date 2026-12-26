package ru.aston.hometask.task3.strategy;

public class LiquidCooling implements CoolingStrategy {
    @Override
    public void cool() {
        System.out.println("Охлаждение: жидкостная система");
    }
}
