package ru.aston.hometask.task3.decorator;

public class GpuDecorator extends PcDecorator {

    public GpuDecorator(Pc pc) {
        super(pc);
    }

    @Override
    public int getPrice() {
        return pc.getPrice() + 40000;
    }

    @Override
    public String getDescription() {
        return pc.getDescription() + " + видеокарта RTX 4070";
    }
}
