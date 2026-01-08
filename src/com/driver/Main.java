package com.driver;

import com.model.Task;
import com.service.ThreadPool;
import com.service.WorkerThread;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
    Task[] task = {
            new Task("Complete Notes Preparation"),
            new Task("Prepare class notes"),
            new Task("Solve DSA problem"),
            new Task("Write project README"),
            new Task("Debug thread pool"),
            new Task("Practice interview questions")
        };
        ThreadPool threadPool = new ThreadPool(3);
        for(Task eachTask: task){
            threadPool.addTasks(eachTask);
        }
        threadPool.shutDown();
    }
}
