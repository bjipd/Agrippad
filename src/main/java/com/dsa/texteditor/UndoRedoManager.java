package com.dsa.texteditor;

import java.util.ArrayDeque; //Provides the actual stack implementation.
import java.util.Deque; //Provides the interface through which we operate the stack.
import java.util.Optional; //Represents a value that might be absent.

public class UndoRedoManager {
    private final Deque<String> undoStack = new ArrayDeque<>();
    private final Deque<String> redoStack = new ArrayDeque<>();

    public void saveState(String state){
        undoStack.push(state);
    }

    public Optional<String> getUndoState(){
        if(undoStack.isEmpty()) return Optional.empty();
        return Optional.of(undoStack.pop());
    }

    public void saveRedoState(String state){
        redoStack.push(state);
    }

    public Optional<String> getRedoState(){
        if(redoStack.isEmpty()) return Optional.empty();

        return Optional.of(redoStack.pop());
    }

    public void clearRedoStack(){
        redoStack.clear();
    }

    public boolean canUndo(){
        return !undoStack.isEmpty();
    }

    public boolean canRedo(){
        return !redoStack.isEmpty();
    }
}
