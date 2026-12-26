package ru.aston.hometask.task3.strategy;

public class PassiveCooling implements CoolingStrategy {
    @Override
    public void cool() {
        System.out.println("Охлаждение: пассивное, радиаторы без вентиляторов");
    }
}
