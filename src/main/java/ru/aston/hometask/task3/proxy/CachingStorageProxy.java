package ru.aston.hometask.task3.proxy;

import java.util.HashMap;
import java.util.Map;

public class CachingStorageProxy implements Storage {

    private final RealStorage realStorage = new RealStorage();
    private final Map<String, String> cache = new HashMap<>();

    @Override
    public String read(String file) {
        if (cache.containsKey(file)) {
            System.out.println("Кэш: отдаём из памяти: " + file);
            return cache.get(file);
        }

        String data = realStorage.read(file);
        cache.put(file, data);
        return data;
    }
}
