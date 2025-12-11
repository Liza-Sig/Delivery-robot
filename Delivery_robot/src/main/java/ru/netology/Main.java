package ru.netology;

import java.util.*;

public class Main {
    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 1000; i++){
            Thread thr = new RouteThread();
            threads.add(thr);
            thr.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }

        Map.Entry<Integer, Integer> maxEntry = null;
        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (maxEntry == null || entry.getValue() > maxEntry.getValue()){
                maxEntry = entry;
            }
        }

        System.out.println("Самое частое количество повторений " + maxEntry.getKey() + " (встретилось " + maxEntry.getValue() + " раз)");
        System.out.println("Другие размеры: ");
        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()){
            if (!entry.equals(maxEntry)){
                System.out.println("- " + entry.getKey() + " (" + entry.getValue() + " раз)");
            }
        }
    }
    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }
}

class RouteThread extends Thread{
    @Override
    public void run() {
        String route = Main.generateRoute("RLRFR", 100);
        int countR = 0;
        for (char c : route.toCharArray()){
            if (c == 'R') {
                countR++;
            }
        }
        synchronized (Main.sizeToFreq) {
            Main.sizeToFreq.put(countR, Main.sizeToFreq.getOrDefault(countR, 0) + 1);
        }
    }
}