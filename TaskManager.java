import java.util.*;

class Task implements Comparable<Task> {
    private static int counter = 1;
    private final int id;
    private final String taskName;
    private final int priorityLevel;
    private boolean completed;

    public Task(String taskName, int priorityLevel) {
        this.id = counter++;
        this.taskName = taskName;
        this.priorityLevel = priorityLevel;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public int compareTo(Task other) {
        // Sort: higher priority first, then by ID (to keep order consistent)
        int cmp = Integer.compare(other.priorityLevel, this.priorityLevel);
        if (cmp == 0) {
            return Integer.compare(this.id, other.id);
        }
        return cmp;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Task: " + taskName +
                " | Priority: " + priorityLevel +
                " | Status: " + (completed ? "Completed" : "Pending");
    }
}

public class TaskManager {
    private final SortedSet<Task> tasks = new TreeSet<>();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addTask();
                case 2 -> listTasks();
                case 3 -> markTaskCompleted();
                case 4 -> removeTask();
                case 5 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Task Manager v2 ---");
        System.out.println("1) Add Task");
        System.out.println("2) List Tasks");
        System.out.println("3) Mark Task as Completed");
        System.out.println("4) Remove Task");
        System.out.println("5) Exit");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    private void addTask() {
        System.out.print("Enter task name: ");
        String name = scanner.nextLine();
        int priority = readInt("Enter priority (1 low - 10 high): ");
        Task task = new Task(name, priority);
        tasks.add(task);
        System.out.println("Task added: " + task);
    }

    private void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("\n--- Task List ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private void markTaskCompleted() {
        int id = readInt("Enter task ID to mark as completed: ");
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markCompleted();
                System.out.println("Task marked as completed: " + task);
                return;
            }
        }
        System.out.println("Task not found.");
    }

    private void removeTask() {
        int id = readInt("Enter task ID to remove: ");
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task task = iterator.next();
            if (task.getId() == id) {
                iterator.remove();
                System.out.println("Task removed: " + task);
                return;
            }
        }
        System.out.println("Task not found.");
    }

    public static void main(String[] args) {
        new TaskManager().run();
    }
}
