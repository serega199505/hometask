package ru.aston.hometask.task3.decorator;

public class DecoratorMain {
    public static void main(String[] args) {
        Pc pc = new BasePc();
        System.out.println(pc.getDescription() + " — " + pc.getPrice() + " руб.");

        pc = new RamDecorator(pc);
        System.out.println(pc.getDescription() + " — " + pc.getPrice() + " руб.");

        pc = new SsdDecorator(pc);
        System.out.println(pc.getDescription() + " — " + pc.getPrice() + " руб.");

        pc = new GpuDecorator(pc);
        System.out.println(pc.getDescription() + " — " + pc.getPrice() + " руб.");
    }
}
