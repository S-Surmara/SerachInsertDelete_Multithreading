package org.example;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class SearchInsertDelete {
    private Semaphore noSearcher;
    private Semaphore noInserter;

    private ReentrantLock insertMutex;

    public SearchInsertDelete(){
        insertMutex = new ReentrantLock();
        noInserter = new Semaphore(1);
        noSearcher = new Semaphore(1);
    }

    private static class SearcherSwitch {
        private static ReentrantLock lock = new ReentrantLock();
        private static int searcherCnt;
        private static void lock(Semaphore semaphore) throws InterruptedException {
            lock.lock();
            try {
                searcherCnt++;
                if (searcherCnt == 1) semaphore.acquire();
            } finally {
                lock.unlock();
            }
        }

        private static void unlock(Semaphore semaphore) {
            lock.lock();
            try {
                searcherCnt--;
                if (searcherCnt == 0) semaphore.release();
            } finally {
                lock.unlock();
            }
        }
    }
    public void search() throws InterruptedException {
        SearcherSwitch.lock(noSearcher);
        System.out.println("searchers are searching....");
        SearcherSwitch.unlock(noSearcher);
    }

    public void insert() throws InterruptedException {
        insertMutex.lock();
        try {
            noInserter.acquire();
            System.out.println("inserters are inserting element ....");
            noInserter.release();
        } finally {
            insertMutex.unlock();
        }
    }

    public void delete() throws InterruptedException {
        noSearcher.acquire();
        noInserter.acquire();
        System.out.println("deleters entered & deleting ....");
        noInserter.release();
        noSearcher.release();
    }
}
