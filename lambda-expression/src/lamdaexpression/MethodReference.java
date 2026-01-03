package lamdaexpression;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReference {

    public static void main(String[] args) {

        // Static metho reference
        Function<String, Integer> stringIntegerFunction = Integer::parseInt;
        Integer result = stringIntegerFunction.apply("123");
        System.out.println(result);

        String str = "hello";
        Supplier<String> stringSupplier = str::toUpperCase;
        System.out.println(stringSupplier.get());

        List<String> animals = List.of("Cat", "Cow", "Dog", "Horse");
//        Consumer<String> animalConsumer = animal -> System.out.println(animal);
        Consumer<String> animalConsumer = System.out::println;
        animals.forEach(animalConsumer);

        System.out.println("** ***");

        animals.forEach(animal -> {
            if (animal.startsWith("C")) {
                System.out.println(animal);
            }
        });
    }
}
