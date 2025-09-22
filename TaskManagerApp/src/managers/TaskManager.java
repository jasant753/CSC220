package managers;

import tasks.*;
import data_structures.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class TaskManager {
    static Scanner scanner = new Scanner(System.in);

    // === USER MANAGEMENT ===
    
    // HashSet to store unique user IDs to prevent duplicate registrations
    static Set<String> userSet = new HashSet<>();
    
    // HashMap maps user IDs to their respective doubly linked list of tasks
    static Map<String, DoublyLinkedList> userTasks = new HashMap<>();
    
    
    // === TASK DATA STRUCTURES ===
    
    // Stack for undo functionality
    static ActionStack actionStack = new ActionStack();
    
    // Singly linked list to maintain task history
    static SinglyLinkedList history = new SinglyLinkedList();
    
    // Circular linked list to store recurring tasks
    static CircularLinkedList recurringTasks = new CircularLinkedList();
    
    // Binary Search Tree to organize tasks by due dates
    static BinarySearchTree taskTree = new BinarySearchTree();
    
    // Priority queue to handle task execution based on urgency
    static TaskPriorityQueue customPriorityQueue = new TaskPriorityQueue();
    
    // Min heap to get the most urgent task 
    static PriorityQueue<Task> minHeap = new PriorityQueue<>(Comparator.comparingInt(t -> t.priority));
    
    // Max heap to get the least urgent task
    static PriorityQueue<Task> maxHeap = new PriorityQueue<>((a, b) -> b.priority - a.priority);

    // Graph to track task dependencies
    static TaskDependencyGraph dependencyGraph = new TaskDependencyGraph();
    
    // Tracks the currently logged-in user
    static String currentUser;

    
    
    public static void main(String[] args) {
        // === LOGIN PHASE ===
    	
        System.out.print("Enter your username: ");
        currentUser = scanner.nextLine();
        while (!userSet.add(currentUser)) {
            System.out.print("Username already exists. Enter a different username: ");
            currentUser = scanner.nextLine();
        }
        // Initialize user’s DLL of tasks
        userTasks.put(currentUser, new DoublyLinkedList());
        System.out.println("Welcome, " + currentUser + "!");

        displayMenu();
    }

    // === MAIN MENU UI ===
    
    public static void displayMenu() {
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. View all tasks");
            System.out.println("2. View Task history");
            System.out.println("3. Navigate tasks by category");
            System.out.println("4. Add task");
            System.out.println("5. Undo last task");
            System.out.println("6. Redo last task");
            System.out.println("7. View tasks ordered by due date");
            System.out.println("8. Show most urgent task (min priority)");
            System.out.println("9. Show least urgent task (max priority)");
            System.out.println("10. Change user");
            System.out.println("11. Show tasks by user");
            System.out.println("12. Show recurring tasks");
            System.out.println("13. Build priority queue from BST");
            System.out.println("14. Remove top-priority task from queue");
            System.out.println("15. Show dependencies for a task");
            System.out.println("16. Export all reports to text file");


            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    // View all tasks from user's DoublyLinkedList
                    userTasks.get(currentUser).printAll();
                    break;
                    
                case "2":
                    // Print task history stored in SinglyLinkedList
                    history.printAll();
                    break;
                    
                case "3":
                    // Filter user's task list by category
                    System.out.print("Enter category (work, school, personal, other): ");
                    String cat = scanner.nextLine();
                    for (Task t : userTasks.get(currentUser).toList()) {
                        if (t.category.equalsIgnoreCase(cat)) System.out.println(t);
                    }
                    break;
                    
                case "4":
                    addTask();
                    break;
                    
                case "5":
                	// Pops from undo stack, pushes to redo
                    undo();
                    break;
                    
                case "6":
                	// Pops from redo stack, pushes to undo
                    redo();
                    break;
                    
                case "7":
                	// BST sorted by due date
                    taskTree.inorderTraversal(currentUser);
                    break;
                    
                case "8":
                    Task minTask = minHeap.peek();
                    if (minTask != null) System.out.println(minTask);
                    else System.out.println("No tasks found.");
                    break;
                    
                case "9":
                    Task maxTask = maxHeap.peek();
                    if (maxTask != null) System.out.println(maxTask);
                    else System.out.println("No tasks found.");
                    break;
                    
                case "10":
                    changeUser();
                    break;
                    
                case "11":
                    showTasksByUser();
                    break;
                    
                case "12":
                    recurringTasks.printAll(); // CLL traversal
                    break;
                    
                case "13":
                    // Convert BST to list and build priority queue
                    List<Task> bstTasks = taskTree.toList(currentUser);
                    customPriorityQueue.buildFromList(bstTasks);
                    customPriorityQueue.printAll();
                    break;

                case "14":
                    // Removes top task from priority queue and deletes from all structures
                    Task removedTask = customPriorityQueue.removeTopTask();
                    if (removedTask != null) {
                        removeTaskCompletely(removedTask);
                    }
                    customPriorityQueue.printAll();
                    break;
                    
                case "15":
                	// Shows task dependencies
                    System.out.print("Enter task ID to view dependencies: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    for (Task t : userTasks.get(currentUser).toList()) {
                        if (t.id == id) {
                            dependencyGraph.printDependencies(t);
                            break;
                        }
                    }
                    break;

                case "16":
                    exportReport();
                    break;

                case "0":
                    System.out.println("l8r!");
                    return;
                    
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    // === ADD TASK LOGIC ===
    
    public static void addTask() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter category (work, school, personal, other): ");
        String category = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        System.out.print("Enter priority (lower = more urgent): ");
        int priority = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter due date (yyyy-MM-dd): ");
        LocalDate dueDate = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ISO_LOCAL_DATE);

        System.out.print("Is this a recurring task? (yes/no): ");
        String recurringInput = scanner.nextLine().trim().toLowerCase();

        Task task = new Task(title, category, description, priority, dueDate);
        task.userId = currentUser;

        // Add task to all relevant structures
        userTasks.get(currentUser).add(task);
        actionStack.pushUndo(new TaskAction(ActionType.ADD, task));
        history.add("Task added: " + task.title);
        taskTree.insert(task);
        minHeap.add(task);
        maxHeap.add(task);

        if (recurringInput.equals("yes") || recurringInput.equals("y")) {
            recurringTasks.add(task);
        }
        
        System.out.print("Is this task dependent on another task? (yes/no): ");
        String depAnswer = scanner.nextLine().trim().toLowerCase();

        if (depAnswer.equals("yes") || depAnswer.equals("y")) {
            System.out.print("Enter the ID of the task this depends on: ");
            int depId = Integer.parseInt(scanner.nextLine());

            Task dependency = null;
            for (Task t : userTasks.get(currentUser).toList()) {
                if (t.id == depId) {
                    dependency = t;
                    break;
                }
            }

            if (dependency != null) {
                dependencyGraph.addDependency(task, dependency);
                if (dependencyGraph.hasCycle()) {
                    System.out.println("Error: Adding this dependency creates a cycle!");
                    dependencyGraph = new TaskDependencyGraph(); // Reset
                } else {
                    System.out.println("Dependency added.");
                }
            } else {
                System.out.println("Dependency task not found.");
            }
        }

    }

    // === UNDO FUNCTION ===
    
    public static void undo() {
        if (!actionStack.isUndoEmpty()) {
            TaskAction action = actionStack.popUndo();
            if (action.type == ActionType.ADD) {
                userTasks.get(currentUser).remove(action.task);
                history.add("Undo add: " + action.task.title);
                actionStack.pushRedo(action);
            }
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    // === REDO FUNCTION ===
    
    public static void redo() {
        if (!actionStack.isRedoEmpty()) {
            TaskAction action = actionStack.popRedo();
            if (action.type == ActionType.ADD) {
                userTasks.get(currentUser).add(action.task);
                history.add("Redo add: " + action.task.title);
                actionStack.pushUndo(action);
            }
        } else {
            System.out.println("Nothing to redo.");
        }
    }

    // === SWITCH USER ===
    
    public static void changeUser() {
        System.out.print("Enter new username: ");
        String newUser = scanner.nextLine();
        while (!userSet.add(newUser)) {
            System.out.print("Username already exists. Enter a different username: ");
            newUser = scanner.nextLine();
        }
        userTasks.putIfAbsent(newUser, new DoublyLinkedList());
        currentUser = newUser;
        System.out.println("Switched to user: " + currentUser);
    }

    // === VIEW TASKS BY USER ===
    
    public static void showTasksByUser() {
        System.out.print("Enter username to view their tasks: ");
        String username = scanner.nextLine();
        if (userTasks.containsKey(username)) {
            System.out.println("Tasks for user: " + username);
            userTasks.get(username).printAll();
        } else {
            System.out.println("No tasks found for this user.");
        }
    }

    // === REMOVE TASK FROM ALL DATA STRUCTURES ===
	public static void removeTaskCompletely(Task task) {
	    // Remove from user's task list
	    DoublyLinkedList tasks = userTasks.get(task.userId);
	    if (tasks != null) {
	        tasks.remove(task);
	    }
	
	    // Remove from BST
	    taskTree.delete(task);
	
	    // Remove from minHeap and maxHeap
	    minHeap.remove(task);
	    maxHeap.remove(task);
	
	    // Add to history
	    history.add("Task removed by priority queue: " + task.title);
	}
	
	// Task visualization export
	public static void exportReport() {
	    StringBuilder report = new StringBuilder();

	    report.append("=== All Tasks ===\n");
	    for (Task t : userTasks.get(currentUser).toList()) {
	        report.append(t).append("\n");
	    }

	    report.append("\n=== Recurring Tasks ===\n");
	    if (recurringTasks.isEmpty()) {
	        report.append("No recurring tasks.\n");
	    } else {
	    	for (Task task : recurringTasks.toList()) {
	    	    report.append(task).append("\n");
	    	}
	    }

	    report.append("\n=== Task Dependencies ===\n");
	    for (Task t : userTasks.get(currentUser).toList()) {
	        report.append("Task: ").append(t.title).append("\n");
	        List<Task> deps = dependencyGraph.getDependencies(t);
	        if (deps != null && !deps.isEmpty()) {
	            for (Task d : deps) {
	                report.append("  -> ").append(d.title).append("\n");
	            }
	        } else {
	            report.append("  (No dependencies)\n");
	        }
	    }

	    report.append("\n=== Priority Queue Tasks ===\n");
	    List<Task> bstTasks = taskTree.toList(currentUser);
	    TaskPriorityQueue exportQueue = new TaskPriorityQueue();
	    exportQueue.buildFromList(bstTasks);

	    PriorityQueue<Task> queue = exportQueue.getCopy();
	    while (!queue.isEmpty()) {
	        report.append(queue.poll()).append("\n");
	    }

	    // Write to file
	    try {
	        String filePath = "Task_Report_" + currentUser + ".txt";
	        java.nio.file.Files.write(java.nio.file.Path.of(filePath), report.toString().getBytes());
	        System.out.println("Report exported to: " + filePath);
	    } catch (Exception e) {
	        System.out.println("Failed to export report: " + e.getMessage());
	    }
	}

}