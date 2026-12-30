## Iterator Design Pattern

The Iterator Design Pattern is a behavioral design pattern that allows you to access elements of a collection one by one without exposing its internal data structure.

In simple words: 

Iterator provides a standard way to traverse a collection, whether it is an ArrayList, LinkedList, HashSet, or another data structure.

1. ***Real-life example :***
   Imagine you have a playlist containing 100 songs.

You want to:
- Play the next song.
- Check whether another song exists.
- Move through songs one by one.

You don't need to know whether the playlist internally uses an ArrayList, LinkedList, or another data structure.

2. ***Java implementation :*** ava already provides the Iterator interface.

```aiignore
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
```

3. Where is it used in real-world applications?
- **Java Collections**: ArrayList, LinkedList, HashSet, etc.
- **Database cursor**: Fetch database records one by one.
- **File processing**: Read large files line by line.
- **Tree traversal**: Traverse binary trees without exposing internal implementation.
- **Pagination**: Retrieve records page by page.

4. Iterator vs For loop

###  For loop

- Often uses index-based traversal	
- Uses iterator methods
- May depend on collection structure
- Not equally convenient for every collection
- Can modify elements using index	

### Iterator

- 	Uses iterator methods
- Hides collection structure
- Works with different collection types
- Supports controlled removal using remove()


5. What is the difference between Iterator and ListIterator in Java?

- Iterator supports forward traversal.
- ListIterator supports both forward and backward traversal, and can also add, set, and remove elements.

Java's enhanced for loop (for-each) internally uses an Iterator for objects implementing Iterable (with arrays handled separately).
