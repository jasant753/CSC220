Java Task Management System
By: Justin Santos & Michael Barbachov
===========================

This is a console-based Java Task Management System that allows users to create and manage tasks with a rich set of features powered by advanced data structures.

Features
--------

User Management
- Register and switch between unique users
- User tasks stored separately using HashMap and HashSet

Task Creation
- Each task has a title, category, description, due date, priority
- Tasks can be marked as recurring
- Tasks can be dependent on other tasks

Data Structure Integrations
- DoublyLinkedList: stores tasks for each user
- SinglyLinkedList: maintains a history log of task operations
- CircularLinkedList: manages recurring tasks
- Stack (ActionStack): supports undo/redo of task creation
- BinarySearchTree: organizes tasks by due date for sorted traversal
- MinHeap/MaxHeap: retrieves most/least urgent task
- TaskPriorityQueue: builds a priority queue from tasks in the BST
- TaskDependencyGraph: models task dependencies using a directed graph with cycle detection

Task Dependencies
- When adding a task, user can specify if it depends on another task
- Tasks are added to a directed graph
- Cycles are detected using DFS and rejected to prevent circular dependencies

Reporting and Visualization
- Menu option to export:
  - All user tasks
  - Recurring tasks
  - Task dependencies
  - Priority queue (sorted by urgency)
- Output is written to a .txt file per user


Menu Overview
-------------

1. View all tasks  
2. View task history  
3. Navigate tasks by category  
4. Add task  
5. Undo last task  
6. Redo last task  
7. View tasks ordered by due date  
8. Show most urgent task (min priority)  
9. Show least urgent task (max priority)  
10. Change user  
11. Show tasks by user  
12. Show recurring tasks  
13. Build priority queue from BST  
14. Remove top-priority task from queue  
15. Show dependencies for a task  
16. Export all reports to text file  
0. Exit  

Project Structure
-----------------

- manager/
  - TaskManager.java          main application logic

- tasks/
  - Task.java                 data model for tasks
  - TaskAction.java           for undo/redo
  - ActionType.java           enum for action types

- data_structures/
  - DoublyLinkedList.java     user task list
  - SinglyLinkedList.java     history log
  - CircularLinkedList.java   recurring tasks
  - BinarySearchTree.java     due date sorting
  - TaskPriorityQueue.java    queue from BST
  - TaskDependencyGraph.java  directed graph for dependencies
  - ActionStack.java          undo/redo logic

