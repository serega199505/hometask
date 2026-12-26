package ru.aston.hometask.task3.proxy;

public class RealStorage implements Storage {
    @Override
    public String read(String file) {
        System.out.println("HDD: читаем файл с диска: " + file);
        return "содержимое " + file;
    }
}
