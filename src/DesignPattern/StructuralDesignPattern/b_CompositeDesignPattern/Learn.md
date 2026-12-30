## Composite Design Pattern

The Composite Design Pattern is a structural design pattern that allows us to compose objects into a tree-like structure and treat individual objects and groups of objects uniformly through a common interface.

In simple words, a client can perform the same operation on a single object and a collection of objects without knowing their internal structure.

***1. Real-world example*** – File System
   Consider a file system on your laptop.

![img.png](img.png)

There are two types of objects.
- File — Contains actual data and has its own size.
- Folder — Can contain files as well as other folders.
  Suppose you want to calculate the size of any file or folder.

```aiignore
file.getSize();
folder.getSize();
```
2. Components of Composite Design Pattern
   There are four participants.

| Component | Responsibility | Example |
|---|---|---|
| **Component** | Common interface for all objects | FileSystemComponent |
| **Leaf** | Individual object without children | File |
| **Composite** | Contains and manages child components | Folder |
| **Client** | Performs operations through the common interface | Main |

