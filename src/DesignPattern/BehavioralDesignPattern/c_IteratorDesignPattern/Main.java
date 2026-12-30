package DesignPattern.BehavioralDesignPattern.c_IteratorDesignPattern;

public class Main {
    public  static void main(String[] args) {
        NumberCollection collection = new NumberCollection();
        Iterator iterator = collection.iterator();
        while (iterator.hasNext()) {
            System.out.print(", "+iterator.next());
        }
    }
}
