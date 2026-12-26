package ru.aston.hometask.task3.builder;

public class ComputerConfig {

    private final String cpu;
    private final int ramGb;
    private final String gpu;
    private final int ssdGb;
    private final boolean liquidCooling;

    private ComputerConfig(Builder b) {
        this.cpu = b.cpu;
        this.ramGb = b.ramGb;
        this.gpu = b.gpu;
        this.ssdGb = b.ssdGb;
        this.liquidCooling = b.liquidCooling;
    }

    @Override
    public String toString() {
        return "Конфигурация ПК{\n"
                + "  CPU: " + cpu + "\n"
                + "  RAM: " + ramGb + " ГБ\n"
                + "  GPU: " + gpu + "\n"
                + "  SSD: " + ssdGb + " ГБ\n"
                + "  Жидкостное охлаждение: " + (liquidCooling ? "да" : "нет") + "\n"
                + "}";
    }

    public static class Builder {
        private String cpu = "не указан";
        private int ramGb;
        private String gpu = "встроенная";
        private int ssdGb;
        private boolean liquidCooling;

        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder ram(int gb) {
            this.ramGb = gb;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder ssd(int gb) {
            this.ssdGb = gb;
            return this;
        }

        public Builder liquidCooling() {
            this.liquidCooling = true;
            return this;
        }

        public ComputerConfig build() {
            return new ComputerConfig(this);
        }
    }
}
