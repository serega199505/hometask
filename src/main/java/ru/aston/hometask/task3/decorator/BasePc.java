package ru.aston.hometask.task3.decorator;

public class BasePc implements Pc {

    @Override
    public int getPrice() {
        return 30000;
    }

    @Override
    public String getDescription() {
        return "Базовый ПК (CPU + материнка)";
    }
}
