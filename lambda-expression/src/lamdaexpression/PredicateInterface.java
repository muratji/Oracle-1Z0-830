package lamdaexpression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Predicate;

public class PredicateInterface {

    public static void main(String[] args) {
        /*Predicate<String> p0 = s -> s.equals("Java");
        var r0 = p0.test("Java");
        System.out.println("result0 = " + r0);

        Predicate<Integer> p1 = i -> (i < 10);
        System.out.println("result1 = " + p1.test(5));

        Predicate<Integer> p2 = i -> i < 5;
//        var r2 = p1.or(p2).test(5);
        var r2 = p1.and(p2).test(5);
        System.out.println("result2 = " + r2);*/

        /*ArrayList<String> animals = new ArrayList<>();
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Cow");
        animals.add("Ant");
        animals.add("Lion");

        System.out.println("animals = " + animals);
        animals.removeIf(a -> a.equals("Ant"));
        System.out.println("animals = " + animals);*/

        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier: ");
        int n = sc.nextInt();

         if (isEven(n, integer -> integer % 2 == 0)) {
             System.out.println(n + " est un nombre pair");
         } else {
             System.out.println(n + " est un nombre impair");
         }

         sc.close();
    }

    public static boolean isEven(int i, Predicate<Integer> p) {
        return p.test(i);
    }
}
