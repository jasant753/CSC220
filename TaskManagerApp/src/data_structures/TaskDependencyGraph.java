package data_structures;

import tasks.Task;
import java.util.*;

public class TaskDependencyGraph {
    private Map<Task, List<Task>> adjacencyList = new HashMap<>();

    public void addTask(Task task) {
        adjacencyList.putIfAbsent(task, new ArrayList<>());
    }

    // Adds a dependency (taskA depends on taskB)
    public void addDependency(Task taskA, Task taskB) {
        addTask(taskA);
        addTask(taskB);
        adjacencyList.get(taskA).add(taskB);
    }

    // Print all dependencies for a task
    public void printDependencies(Task task) {
        List<Task> deps = adjacencyList.get(task);
        System.out.println("Dependencies for: " + task.title);
        if (deps != null && !deps.isEmpty()) {
            for (Task d : deps) System.out.println(" -> " + d.title);
        } else {
            System.out.println("No dependencies.");
        }
    }

    // Detects cycles using DFS
    public boolean hasCycle() {
        Set<Task> visited = new HashSet<>();
        Set<Task> recStack = new HashSet<>();

        for (Task t : adjacencyList.keySet()) {
            if (detectCycleDFS(t, visited, recStack)) return true;
        }
        return false;
    }

    private boolean detectCycleDFS(Task current, Set<Task> visited, Set<Task> recStack) {
        if (recStack.contains(current)) return true;
        if (visited.contains(current)) return false;

        visited.add(current);
        recStack.add(current);
        for (Task neighbor : adjacencyList.getOrDefault(current, new ArrayList<>())) {
            if (detectCycleDFS(neighbor, visited, recStack)) return true;
        }
        recStack.remove(current);
        return false;
    }
    
    public List<Task> getDependencies(Task task) {
        return adjacencyList.getOrDefault(task, new ArrayList<>());
    }

}
