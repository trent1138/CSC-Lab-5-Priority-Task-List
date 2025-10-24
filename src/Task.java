public class Task implements Priority {

    private String task;
    private int priority;

    public Task(String task, int priority) {
        this.task = task;
        setPriority(priority);
    }

    @Override
    public void setPriority(int priority) {
        if (priority >= 1 && priority <= 5) {
            this.priority = priority;
        } else {
            System.out.println("Priority must be between 1 and 5. Setting to 3.");
            this.priority = 3;
        }

    }

    @Override
    public int getPriority() {
        return priority;
    }


    public String getTask() {
        return task;
    }

    public String toString() {
        return task + "priority: " + priority;
    }



}
