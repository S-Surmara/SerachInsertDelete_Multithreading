package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SearchInsertDelete sid = new SearchInsertDelete();

        ExecutorService executor = Executors.newFixedThreadPool(9);

        // 3 Searchers
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            executor.submit(() -> {
                try {
                    System.out.println("Searcher-" + id + " waiting...");
                    sid.search();
                    System.out.println("Searcher-" + id + " done.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // 3 Inserters
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            executor.submit(() -> {
                try {
                    System.out.println("Inserter-" + id + " waiting...");
                    sid.insert();
                    System.out.println("Inserter-" + id + " done.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // 3 Deleters
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            executor.submit(() -> {
                try {
                    System.out.println("Deleter-" + id + " waiting...");
                    sid.delete();
                    System.out.println("Deleter-" + id + " done.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("\nAll threads completed.");
    }
}
