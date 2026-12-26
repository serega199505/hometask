package ru.aston.hometask.task3.proxy;

public class ProxyMain {
    public static void main(String[] args) {
        Storage storage = new CachingStorageProxy();

        storage.read("movie.mp4");

        storage.read("movie.mp4");

        storage.read("data.pdf");

        storage.read("data.pdf");
    }
}
