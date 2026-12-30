package DesignPattern.BehavioralDesignPattern.c_IteratorDesignPattern;

import java.util.List;

public class NumberCollection {
    List<Integer> list=List.of(2,3,5,7,8,3,7,2,7,8,3,8);
    public Iterator<Integer> iterator() {

        return new Iterator<Integer>() {

            int index = 0;

            public Boolean hasNext() {
                return index < list.size();
            }

            public Integer next() {
                return list.get(index++);
            }
        };
    }
}
