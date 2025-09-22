// Stack function to enable undo/redo functionality for task edits.
package data_structures;

import tasks.TaskAction;
import java.util.Stack;

public class ActionStack {
    // Stack to store performed actions for undo
    private Stack<TaskAction> undoStack = new Stack<>();
    
    // Stack to store undone actions for redo
    private Stack<TaskAction> redoStack = new Stack<>();

    // Push a new action to the undo stack (and clear redo stack)
    public void pushUndo(TaskAction action) {
        undoStack.push(action);
        // Clears redo stack whenever a new action is performed
        redoStack.clear();
    }

    // Push an undone action to the redo stack
    public void pushRedo(TaskAction action) {
        redoStack.push(action);
    }

    // Pop the most recent action from the undo stack
    public TaskAction popUndo() {
        if (!undoStack.isEmpty()) {
            return undoStack.pop();
        }
        return null;
    }

    // Pop the most recent action from the redo stack
    public TaskAction popRedo() {
        if (!redoStack.isEmpty()) { return redoStack.pop(); }
        return null;
    }

    // Checker functions
    public boolean isUndoEmpty() {
        return undoStack.isEmpty();
    }  // Returns if the stack is empty or not
    public boolean isRedoEmpty() {
        return redoStack.isEmpty();
    }  //

    // Clear function (fully clears the stack)
    public void clear() { undoStack.clear(); redoStack.clear(); }
}
