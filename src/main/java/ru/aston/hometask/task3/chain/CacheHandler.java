package ru.aston.hometask.task3.chain;

import java.util.HashMap;
import java.util.Map;

public abstract class CacheHandler {
    protected final String name;
    protected CacheHandler next;
    protected Map<String, String> storage = new HashMap<>();

    protected CacheHandler(String name) {
        this.name = name;
    }

    public CacheHandler setNext(CacheHandler next) {
        this.next = next;
        return next;
    }

    public void put(String key, String value) {
        storage.put(key, value);
    }

    public String handle(String key) {
        if (storage.containsKey(key)) {
            System.out.println("  " + name + ": HIT  " + key + " = " + storage.get(key));
            return storage.get(key);
        }

        System.out.println("  " + name + ": MISS " + key);

        if (next != null) {
            return next.handle(key);
        }

        System.out.println("  " + name + ": данных нет нигде");
        return null;
    }
}
