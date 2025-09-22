// BST for organizing tasks by due date

package data_structures;

import java.util.ArrayList;
import java.util.List;

import tasks.Task;

public class BinarySearchTree {
	
    // Internal node structure holding a Task and links to left and right subtrees
    private class Node {
		Task task;
        Node left, right;
        Node(Task task) { this.task = task; }
    }

	// Setting a root node (allocating the space)
    private Node root;

    // Insert tasks based on due dates
    public void insert(Task task) {
        root = insertRec(root, task);
    }

    private Node insertRec(Node root, Task task) {
        // Tree is empty
		if (root == null) return new Node(task);
        
        // Compare by due date (earlier due date goes left)
        if (task.dueDate.isBefore(root.task.dueDate))
			root.left = insertRec(root.left, task);    // Goes left in the BST
        else
			root.right = insertRec(root.right, task);  // Goes right in the BST

		// Tree is full therefore we just return the root
		return root;
    }
    
    // Inorder traversal for sorting output
    public void inorderTraversal(String userId) {
        inorderRec(root, userId);
    }

	// Recursive traversal for In - Order -> LEFT -> ROOT -> RIGHT
    private void inorderRec(Node root, String userId) {
        // Checks if tree exists (as you traverse by roots)
		if (root != null) {
            inorderRec(root.left, userId);   // traverses deeper into the left path
            if (root.task.userId.equals(userId)) { System.out.println(root.task); }  // Root
			inorderRec(root.right, userId);  // traverses deeper into the right path
        }
    }
    
    public void clear() {
        root = null;
    }  // Clears the tree

    // Convert to list for use in priority queue
	public List<Task> toList(String userId) {
	    List<Task> result = new ArrayList<>();
	    inorderToList(root, result, userId);
	    return result;
	}
	
	private void inorderToList(Node node, List<Task> list, String userId) {
	    if (node != null) {
	        inorderToList(node.left, list, userId);
	        if (node.task.userId.equals(userId)) {
	            list.add(node.task);
	        }
	        inorderToList(node.right, list, userId);
	    }
	}
	
	
	public void delete(Task task) {
	    root = deleteRec(root, task);
	}
	
	private Node deleteRec(Node root, Task task) {
	    if (root == null) return root;
	
	    if (task.dueDate.isBefore(root.task.dueDate)) {
	        root.left = deleteRec(root.left, task);
	    } else if (task.dueDate.isAfter(root.task.dueDate)) {
	        root.right = deleteRec(root.right, task);
	    } else {
	        // Matching node found - check if tasks are same or add more conditions if needed
	        if (!root.task.title.equals(task.title)) {
	            // Handle duplicates or multiple tasks on same due date
	            root.right = deleteRec(root.right, task);
	            return root;
	        }
	        // node with only one child or no child
	        if (root.left == null) return root.right;
	        else if (root.right == null) return root.left;
	
	        // node with two children: get inorder successor
	        root.task = minValue(root.right);
	        root.right = deleteRec(root.right, root.task);
	    }
	    return root;
	}
	
    // Helper to find in-order successor (smallest task in right subtree)
	private Task minValue(Node node) {
	    Task minv = node.task;
	    while (node.left != null) {
	        minv = node.left.task;
	        node = node.left;
	    }
	    return minv;
	}

}
