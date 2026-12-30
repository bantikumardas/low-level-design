package DesignPattern.BehavioralDesignPattern.j_MementoDesignPattern;

import java.util.*;

class History {

    private final Deque<TextEditor.Memento> history =
            new ArrayDeque<>();

    public void push(TextEditor.Memento memento) {
        history.push(memento);
    }

    public TextEditor.Memento pop() {
        return history.pop();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }
}