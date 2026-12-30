package DesignPattern.BehavioralDesignPattern.j_MementoDesignPattern;

public class TextEditor {
    private String content = "";

    public void write(String text) {
        content += text;
    }

    public String getContent() {
        return content;
    }

    // Create snapshot
    public Memento save() {
        return new Memento(content);
    }

    // Restore previous state
    public void restore(Memento memento) {
        this.content = memento.content;
    }

    // Memento
    public static final class Memento {
        private final String content;

        private Memento(String content) {
            this.content = content;
        }
    }
}