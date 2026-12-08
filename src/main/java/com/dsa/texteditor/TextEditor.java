package com.dsa.texteditor;

import java.util.Objects;

public class TextEditor {
    private final StringBuilder text;
    private final UndoRedoManager undoRedoManager;

    public TextEditor() {
        this.text = new StringBuilder();
        this.undoRedoManager = new UndoRedoManager();
    }

    public void type(String newText) {

        Objects.requireNonNull(newText, "Text cannot be null");

        if(newText.isEmpty()) return;

        undoRedoManager.saveState(text.toString());
        
        undoRedoManager.clearRedoStack();

        text.append(newText);
    }

    public void undo(){
        //	Checks whether a previous state exists.
        if(!undoRedoManager.canUndo()) return;

        //Saves the current document for possible Redo.
        undoRedoManager.saveRedoState(text.toString());

        undoRedoManager.getUndoState().ifPresent(previousState -> {
            text.setLength(0);
            text.append(previousState);
        });
    }

    public void redo(){
        if(!undoRedoManager.canRedo()) return;

        undoRedoManager.saveState(text.toString());

        undoRedoManager.getRedoState().ifPresent(nextState -> {
            text.setLength(0);
            text.append(nextState);
        });
    }

    public String getDocument(){
        return text.toString();
    }

    public void clear(){
        if(text.length() == 0) return;

        undoRedoManager.saveState(text.toString());

        undoRedoManager.clearRedoStack();

        text.setLength(0);
    }
}
