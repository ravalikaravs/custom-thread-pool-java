package com.service;
import com.model.Task;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ThreadPool {
    private LinkedList<Task> taskQueue = new LinkedList<>();
    private List<Thread> workers = new ArrayList<>();
    private int poolSize;
    private volatile boolean isRunning = true;
    public ThreadPool(int poolSize){
        this.poolSize = poolSize;
        ThreadPool pool = this;
        for(int i=0;i<poolSize;i++){
            WorkerThread workerThread = new WorkerThread(taskQueue, pool);
            Thread thread = new Thread(workerThread);
            workers.add(thread);
            thread.start();
        }
    }

    public void addTasks(Task task){
        synchronized (taskQueue){
            taskQueue.add(task);
            taskQueue.notify();
        }
    }

    public boolean isRunning(){
        return isRunning;
    }

    public void shutDown(){
        isRunning = false;
        synchronized (taskQueue){
            taskQueue.notify();
        }
    }
}
