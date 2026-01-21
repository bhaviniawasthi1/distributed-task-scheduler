package scheduler;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;

public class TaskScheduler {

    private final PriorityBlockingQueue<Task> taskQueue;
    private final ExecutorService workerPool;

    public TaskScheduler(int workerCount) {
        taskQueue = new PriorityBlockingQueue<>();
        workerPool = Executors.newFixedThreadPool(workerCount);

        for (int i = 0; i < workerCount; i++) {
            workerPool.submit(new Worker(taskQueue));
        }
    }

    public void submitTask(Task task) {
        taskQueue.offer(task);
        System.out.println("Task submitted: " + task.getTaskId());
    }

    public void shutdown() {
        workerPool.shutdown();
    }
}
