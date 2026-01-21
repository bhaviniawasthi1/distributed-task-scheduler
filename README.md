# 📘 Distributed Task Scheduler (Java)

A **Java-based distributed task scheduling system** that simulates execution of tasks across multiple workers using **concurrency, priority scheduling, and retry handling**.
Designed to demonstrate **core backend and system design concepts** commonly asked in software engineering interviews.

---

## 🚀 Features

* Priority-based task scheduling (**HIGH / MEDIUM / LOW**)
* Concurrent execution using a configurable **worker thread pool**
* Thread-safe scheduling using `PriorityBlockingQueue`
* Automatic retry handling with bounded retry attempts
* Explicit task lifecycle tracking (`PENDING → RUNNING → SUCCESS / FAILED / RETRYING`)
* Fault-tolerant execution with failure simulation
* Modular, extensible architecture

---

## 🧠 System Architecture

```
Client
  │
  ▼
TaskScheduler
  │
  ▼
PriorityBlockingQueue (Thread-Safe)
  │
  ▼
Worker Pool (Multiple Threads)
  │
  ▼
Task Executor
```

* **TaskScheduler** acts as the central coordinator
* **Workers** pull tasks concurrently from the queue
* **Tasks** are ordered automatically based on priority
* **Failures** trigger retries based on retry policy

---

## 🧩 Core Components

| Component       | Responsibility                                               |
| --------------- | ------------------------------------------------------------ |
| `Task`          | Encapsulates executable logic, priority, retries, and status |
| `TaskPriority`  | Defines execution priority                                   |
| `TaskStatus`    | Tracks task lifecycle                                        |
| `TaskScheduler` | Accepts tasks and manages worker pool                        |
| `Worker`        | Executes tasks concurrently                                  |
| `RetryPolicy`   | Controls retry eligibility                                   |
| `TaskExecutor`  | Isolates execution logic                                     |

---

## ⚙️ Technologies & Concepts Used

* Java 8+
* Multithreading & Concurrency
* `ExecutorService`
* `PriorityBlockingQueue`
* Thread synchronization
* Object-Oriented Design (OOP)
* Fault tolerance & retry strategies
* Modular package-based architecture
* Git & GitHub

---

## ▶️ How to Run

1. Clone the repository
2. Open the project in **IntelliJ IDEA** or **VS Code**
3. Run `Main.java`
4. Observe:

    * Parallel execution
    * Priority-based scheduling
    * Retry attempts on failure
    * Task status transitions in logs

---

## 📌 Sample Output (Expected)

```
Task submitted: T1 | Priority: HIGH
Task submitted: T2 | Priority: MEDIUM
Thread-1 running task: T1
Task SUCCESS: T1
Thread-2 running task: T2
Task FAILED: T2
Retrying task: T2
```

---

## 🔍 Design Decisions

* **PriorityBlockingQueue** chosen for thread safety and automatic task ordering
* **Runnable** used to decouple execution logic from scheduling
* **RetryPolicy** separated to allow future extensions (backoff, delays)
* Status tracking added to improve observability and debugging
* Simulated distribution using worker threads to reflect real-world schedulers

---

## 📈 Future Enhancements

* Persistent task storage (database)
* Delayed and cron-based scheduling
* Distributed deployment across nodes
* Metrics and monitoring integration
* REST API for task submission
* Leader election and failover handling

---

## 🧑‍💻 Author

**Bhavini Awasthi**

- B.Tech Computer Science & Engineering
- Birla Institute of Technology, Mesra 
- 🔗 GitHub: [https://github.com/bhaviniawasthi1](https://github.com/bhaviniawasthi1)
- 🔗 LinkedIn: [https://www.linkedin.com/in/bhaviniawasthi](https://www.linkedin.com/in/bhaviniawasthi)

---

## 🏁 Summary

This project demonstrates how **real-world schedulers** are designed using **core Java concurrency primitives**.
It focuses on **correctness, scalability, fault tolerance, and clean architecture**, making it suitable for **backend and system design interviews**.

---