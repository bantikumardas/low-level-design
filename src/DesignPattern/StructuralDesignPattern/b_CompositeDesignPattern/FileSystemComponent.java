package DesignPattern.StructuralDesignPattern.b_CompositeDesignPattern;

public interface FileSystemComponent {
    long getSize();
    void display(String parentPath);
    default void display() {
        display("");
    }
}
