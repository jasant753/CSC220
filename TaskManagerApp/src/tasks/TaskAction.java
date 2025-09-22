package tasks;

public class TaskAction {
    public ActionType type;
    public Task task;

    public TaskAction(ActionType type, Task task) {
        this.type = type;
        this.task = task;
    }
}