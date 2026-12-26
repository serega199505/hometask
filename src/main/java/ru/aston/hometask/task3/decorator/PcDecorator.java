package ru.aston.hometask.task3.decorator;

public abstract class PcDecorator implements Pc {

    protected final Pc pc;

    public PcDecorator(Pc pc) {
        this.pc = pc;
    }
}
