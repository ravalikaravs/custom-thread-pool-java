package com.service;

import com.model.Task;

import java.util.LinkedList;

public class WorkerThread  implements Runnable{
    private LinkedList<Task> taskQueue;
    private ThreadPool threadPool;
    public WorkerThread(LinkedList<Task> taskQueue, ThreadPool pool){
        this.taskQueue = taskQueue;
        this.threadPool = pool;
    }
    public void run(){
        while(true){
            Task task;
            synchronized (taskQueue){
                while(taskQueue.isEmpty() && threadPool.isRunning()){
                    try{
                        taskQueue.wait();
                    }
                    catch(InterruptedException e){}
                }
                if(!threadPool.isRunning() && taskQueue.isEmpty()){
                    break;
                }
                task = taskQueue.removeFirst();
            }
            System.out.println(Thread.currentThread().getName()+" executes the task "+task);
        }
    }
}
