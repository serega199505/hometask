package ru.aston.hometask.task3.decorator;

public class SsdDecorator extends PcDecorator {

    public SsdDecorator(Pc pc) {
        super(pc);
    }

    @Override
    public int getPrice() {
        return pc.getPrice() + 6000;
    }

    @Override
    public String getDescription() {
        return pc.getDescription() + " + SSD 1 ТБ";
    }
}
