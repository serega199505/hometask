package ru.aston.hometask.task3.chain;

public class ChainMain {
    public static void main(String[] args) {
        CacheHandler l1 = new L1Cache();
        CacheHandler l2 = new L2Cache();
        CacheHandler l3 = new L3Cache();
        CacheHandler ram = new RamHandler();

        l1.setNext(l2);
        l2.setNext(l3);
        l3.setNext(ram);

        l1.put("a", "значение A");
        l2.put("b", "значение B");
        l3.put("c", "значение C");
        ram.put("d", "значение D");

        System.out.println("=== Запрос 'a' (должен найтись в L1) ===");
        l1.handle("a");

        System.out.println();
        System.out.println("=== Запрос 'b' (L1 miss -> L2 hit) ===");
        l1.handle("b");

        System.out.println();
        System.out.println("=== Запрос 'c' (L1 miss -> L2 miss -> L3 hit) ===");
        l1.handle("c");

        System.out.println();
        System.out.println("=== Запрос 'd' (L1 miss -> L2 miss -> L3 miss -> RAM hit) ===");
        l1.handle("d");

        System.out.println();
        System.out.println("=== Запрос 'e' (нигде нет) ===");
        l1.handle("e");
    }
}
