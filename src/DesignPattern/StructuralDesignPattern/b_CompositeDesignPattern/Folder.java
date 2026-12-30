package DesignPattern.StructuralDesignPattern.b_CompositeDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemComponent{
    private String name;
    private List<FileSystemComponent> children;

    public Folder(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public void add(FileSystemComponent child) {
        children.add(child);
    }

    public  void remove(FileSystemComponent child) {
        children.remove(child);
    }

    @Override
    public long getSize() {
        long size = 0;
        for(FileSystemComponent child : children){
            size += child.getSize();
        }
        return size;
    }

    @Override
    public void display(String parentPath) {
        String currentPath = parentPath + "/" + name;
        System.out.println("Folder : "+currentPath);
        for (FileSystemComponent component : children) {
            component.display(currentPath);
        }
    }
}
