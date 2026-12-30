package DesignPattern.BehavioralDesignPattern.j_MementoDesignPattern;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        history.push(editor.save());
        editor.write("Hello");

        history.push(editor.save());
        editor.write(" World");

        history.push(editor.save());
        editor.write(" Java");

        System.out.println(editor.getContent());

        // Undo
        if (!history.isEmpty()) {
            editor.restore(history.pop());
        }

        System.out.println(editor.getContent());

        // Undo again
        if (!history.isEmpty()) {
            editor.restore(history.pop());
        }

        System.out.println(editor.getContent());
    }
}
