

# Custom Thread Pool in Java

This project is a **manual implementation of a Thread Pool in Java**, built **from scratch** without using `ExecutorService`.
The goal of this project is to understand **how thread pools work internally**.

---

## Project Overview

* A fixed number of worker threads are created at startup
* Tasks are added to a shared queue
* Worker threads reuse themselves to execute multiple tasks
* Threads wait when no tasks are available
* Threads shut down cleanly when the pool is stopped

---

## Key Concepts Used

* Java Threads and Runnable
* Thread reuse (no thread per task)
* Synchronization using `synchronized`
* Inter-thread communication using `wait()` and `notify()`
* Correct use of `while` with `wait()`
* Visibility guarantees using `volatile`
* Graceful shutdown of threads

---

## Project Structure

```
src
 ├── com.model
 │   └── Task.java
 ├── com.service
 │   ├── ThreadPool.java
 │   └── WorkerThread.java
 └── com.driver
     └── Main.java
```

---

## How the Thread Pool Works

1. **ThreadPool**

    * Creates a fixed number of worker threads in the constructor
    * Maintains a shared task queue
    * Adds tasks to the queue and notifies waiting workers
    * Signals shutdown using a shared `volatile` flag

2. **WorkerThread**

    * Waits if the task queue is empty
    * Wakes up when a task is added
    * Removes one task from the queue and executes it
    * Exits cleanly when shutdown is triggered

3. **Main**

    * Creates the thread pool
    * Submits multiple tasks
    * Calls shutdown after task submission

---

## Sample Output

```
Thread-1 executes the task Solve DSA problem
Thread-0 executes the task Prepare class notes
Thread-2 executes the task Write project README

Process finished with exit code 0
```

This confirms:

* Threads are reused
* Tasks are executed concurrently
* Application exits cleanly

---

## Why `volatile` is Used

The `isRunning` flag is marked as `volatile` to ensure that changes made by the ThreadPool are immediately visible to all worker threads.
This allows worker threads to stop correctly during shutdown.

---

## What This Project Does NOT Use

* ExecutorService
* ThreadPoolExecutor
* Any external libraries

Everything is implemented manually to understand the internals.

---

## Learning Outcome

After completing this project, you will understand:

* How thread pools reuse threads
* Why `wait()` must be used inside a `while` loop
* How threads communicate safely
* How graceful shutdown works in multithreaded systems

---

## Author Note

This project was built as part of a structured Java backend learning roadmap, focusing on deep understanding rather than shortcuts.

