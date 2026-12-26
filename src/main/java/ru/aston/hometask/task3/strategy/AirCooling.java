package ru.aston.hometask.task3.strategy;

public class AirCooling implements CoolingStrategy {
    @Override
    public void cool() {
        System.out.println("Охлаждение: кулеры гоняют воздух");
    }
}
