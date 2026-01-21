package scheduler;

public class Task implements Comparable<Task> {

    private final String taskId;
    private final Runnable action;
    private final TaskPriority priority;
    private int retryCount;
    private final int maxRetries;
    private TaskStatus status;

    public Task(String taskId, Runnable action, TaskPriority priority, int maxRetries) {
        this.taskId = taskId;
        this.action = action;
        this.priority = priority;
        this.maxRetries = maxRetries;
        this.retryCount = 0;
        this.status = TaskStatus.PENDING;
    }

    public String getTaskId() {
        return taskId;
    }

    public Runnable getAction() {
        return action;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public int getMaxRetries() {
        return maxRetries;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void incrementRetry() {
        retryCount++;
    }

    @Override
    public int compareTo(Task other) {
        return other.priority.ordinal() - this.priority.ordinal();
    }
}
