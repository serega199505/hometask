package ru.aston.hometask.task3.strategy;

public class Computer {

    private CoolingStrategy strategy;

    public void setCoolingStrategy(CoolingStrategy strategy) {
        this.strategy = strategy;
    }

    public void runHeavyTask() {
        if (strategy == null) {
            System.out.println("Стратегия охлаждения не выбрана!");
            return;
        }
        System.out.println("Выполняем стресс тест...");
        strategy.cool();
    }
}
