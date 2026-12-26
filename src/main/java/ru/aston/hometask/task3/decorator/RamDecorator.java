package ru.aston.hometask.task3.decorator;

public class RamDecorator extends PcDecorator {

    public RamDecorator(Pc pc) {
        super(pc);
    }

    @Override
    public int getPrice() {
        return pc.getPrice() + 8000;
    }

    @Override
    public String getDescription() {
        return pc.getDescription() + " + 16 ГБ RAM";
    }
}
