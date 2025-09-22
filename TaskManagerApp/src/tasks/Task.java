package tasks;

import java.time.LocalDate;

public class Task implements Comparable<Task> {
    // === STATIC COUNTER FOR UNIQUE TASK IDS ===
    private static int globalId = 1;
    
    // === TASK FIELDS ===
    
    public int id; 					// Unique identifier for each task
    public String title; 			// Name of task
    public String category;			// Task category (e.g., work, school, etc.)
    public String description;  	// Full task description
    public int priority;			// Priority value (lower = more urgent)
    public LocalDate dueDate;		// Due date for the task
    public String userId;			// ID of the user who created the task
    
    // Pointers used for linked list implementations (e.g., DoublyLinkedList)
    public Task next, prev;

    // === CONSTRUCTOR ===
    public Task(String title, String category, String description, int priority, LocalDate dueDate) {
        this.id = globalId++; // Auto-increment ID
        this.title = title;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    // Allows sorting or prioritizing tasks in min-heaps, priority queues, etc.
    @Override
    public int compareTo(Task other) {
        return Integer.compare(this.priority, other.priority);
    }

    // Displays a readable summary of the task details
    @Override
    public String toString() {
        return "[" + id + "] " + title + " | " + category + " | Priority: " + priority + " | Due: " + dueDate + " | User: " + userId;
    }
} 
