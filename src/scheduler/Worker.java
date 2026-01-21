package scheduler;

import executor.TaskExecutor;
import retry.RetryPolicy;

import java.util.concurrent.PriorityBlockingQueue;

public class Worker implements Runnable {

    private final PriorityBlockingQueue<Task> taskQueue;

    public Worker(PriorityBlockingQueue<Task> taskQueue) {
        this.taskQueue = taskQueue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Task task = taskQueue.take();

                try {
                    task.setStatus(TaskStatus.RUNNING);
                    System.out.println(
                            Thread.currentThread().getName() +
                                    " running task: " + task.getTaskId() +
                                    " | Priority: " + task.getPriority()
                    );

                    TaskExecutor.execute(task);

                    task.setStatus(TaskStatus.SUCCESS);
                    System.out.println("Task SUCCESS: " + task.getTaskId());

                } catch (Exception e) {

                    task.setStatus(TaskStatus.FAILED);
                    System.out.println("Task FAILED: " + task.getTaskId());

                    if (RetryPolicy.shouldRetry(task)) {
                        task.incrementRetry();
                        task.setStatus(TaskStatus.RETRYING);
                        taskQueue.offer(task);
                        System.out.println("Retrying task: " + task.getTaskId());
                    } else {
                        System.out.println("Task permanently failed: " + task.getTaskId());
                    }
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}