import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Collectors;

class StreamDemo2 {

    public static void main(String args[]) {

        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);

             }
                     
        List<Integer> evenNumbers=list.stream().filter(i->i%2==0).collect(Collectors.toList());
        System.out.println(evenNumbers);
        }

    }

