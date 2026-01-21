package retry;

import scheduler.Task;

public class RetryPolicy {

    public static boolean shouldRetry(Task task) {
        return task.getRetryCount() < task.getMaxRetries();
    }
}
