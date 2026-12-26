package ru.aston.hometask.task3.builder;

public class BuilderMain {
    public static void main(String[] args) {
        ComputerConfig gamingPc = new ComputerConfig.Builder()
                .cpu("Intel Core i7-13700K")
                .ram(32)
                .gpu("NVIDIA RTX 4070")
                .ssd(1000)
                .liquidCooling()
                .build();

        System.out.println("Игровой ПК:");
        System.out.println(gamingPc);

        ComputerConfig officePc = new ComputerConfig.Builder()
                .cpu("Intel Core i3-12100")
                .ram(8)
                .ssd(256)
                .build();

        System.out.println("Офисный ПК:");
        System.out.println(officePc);
    }
}
