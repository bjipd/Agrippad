package com.dsa.texteditor;

public class UndoRedoManagerTest {

    public static void main(String[] args) {

    UndoRedoManager manager = new UndoRedoManager();

    System.out.println(manager.canUndo());
    System.out.println(manager.canRedo());

    manager.saveState("A");
    manager.saveRedoState("AB");

    System.out.println(manager.canUndo());
    System.out.println(manager.canRedo());
}
}