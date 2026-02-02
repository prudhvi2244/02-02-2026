import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class StreamDemo7 {

    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<Integer>();

        numbers.add(100);
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        Optional<Integer> opt = numbers.stream().findFirst();

        if (opt.isPresent()) {
            System.out.println("First element is: " + opt.get());
        } else {
            System.out.println("List is empty");
        }

        // for (int i = 1; i <= 10; i++) {
        // numbers.add(i);
        // }
        // int sum = 1;
        // for (Integer num : numbers) {
        // sum *= num;
        // }

        // int sum1 = numbers.stream().reduce(1, (a, b) -> a * b);

        // System.out.println("Product of numbers from 1 to 10 is: " + sum);
        // System.out.println("Product using reduce is: " + sum1);

    }

}