// Priority Queue to handle task execution based on urgency

package data_structures;

import tasks.Task;
import java.util.PriorityQueue;
import java.util.List;

public class TaskPriorityQueue {
    private PriorityQueue<Task> queue;

    public TaskPriorityQueue() {
        // Lower priority number = higher urgency
        queue = new PriorityQueue<>((a, b) -> a.priority - b.priority);
    }

    // Build queue from task list
    public void buildFromList(List<Task> tasks) {
        queue.clear();
        for (Task task : tasks) {
            queue.offer(task);
        }
    }

    // Show all tasks in the queue (without removing)
    public void printAll() {
        if (queue.isEmpty()) {
            System.out.println("Priority queue is empty.");
            return;
        }

        System.out.println("Tasks in priority queue (lower = more urgent):");

        // Create a copy to poll from so original queue remains intact
        PriorityQueue<Task> copy = new PriorityQueue<>(queue);

        while (!copy.isEmpty()) {
            System.out.println(copy.poll());
        }
    }


    // Remove the highest priority task
    public Task removeTopTask() {
        if (queue.isEmpty()) {
            System.out.println("Priority queue is empty.");
            return null;
        }
        Task removed = queue.poll();
        System.out.println("Removed top priority task: " + removed.title);
        return removed;
    }


    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    public PriorityQueue<Task> getCopy() {
        return new PriorityQueue<>(queue);
    }

}
