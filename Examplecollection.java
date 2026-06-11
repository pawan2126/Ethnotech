package collections;

import java.util.*;

public class Examplecollection {
    public static void main(String[] args) {

        System.out.println("Set programs - HashSet, TreeSet, LinkedHashSet");

        Set<Integer> Rollno = new HashSet<>();
        Rollno.add(1);
        Rollno.add(2);
        Rollno.add(3);

        System.out.println("This is for Set");
        System.out.println("============ HashSet ============");

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(101);
        numbers.add(102);
        numbers.add(103);
        numbers.add(103); // Duplicate value, won't be added

        System.out.println("HashSet does not maintain insertion order");
        System.out.println("Find the number 101: " + numbers.contains(101));

        System.out.println("Remove the number 102: " + numbers.remove(102));

        System.out.println("Printed HashSet Numbers: " + numbers);

        LinkedHashSet<Integer> num = new LinkedHashSet<>();

        for (Integer i : numbers) {
            num.add(i);
        }

        System.out.println("Size of the student Numbers: " + num.size());
        System.out.println("Check whether it is empty: " + num.isEmpty());
        System.out.println("Check for contains 101: " + num.contains(101));
    
    Set<Integer> treeSet=new TreeSet<>();
    for(Integer roll:Rollno)
    {
        treeSet.add(roll);
    }
}
}
