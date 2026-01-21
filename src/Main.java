import scheduler.Task;
import scheduler.TaskPriority;
import scheduler.TaskScheduler;

public class Main {

    public static void main(String[] args) {

        TaskScheduler scheduler = new TaskScheduler(3);

        scheduler.submitTask(new Task(
                "T1",
                () -> System.out.println("Executing HIGH priority task"),
                TaskPriority.HIGH,
                2
        ));

        scheduler.submitTask(new Task(
                "T2",
                () -> {
                    System.out.println("Executing MEDIUM priority task");
                    throw new RuntimeException("Simulated failure");
                },
                TaskPriority.MEDIUM,
                3
        ));

        scheduler.submitTask(new Task(
                "T3",
                () -> System.out.println("Executing LOW priority task"),
                TaskPriority.LOW,
                1
        ));
    }
}
