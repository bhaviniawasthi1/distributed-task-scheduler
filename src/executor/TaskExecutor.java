package executor;

import scheduler.Task;

public class TaskExecutor {

    public static void execute(Task task) throws Exception {
        task.getAction().run();
    }
}
