import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Collectors;

class StreamDemo3 {

    public static void main(String args[]) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("date");
        list.add("elderberry");
        
        // for(String fruit : list) {
        //     if(fruit.length() > 5) {
        //         System.out.println(fruit);
        //     }
        // }

        List<String> longFruits = list.stream()
                                      .filter(fruit -> fruit.length() > 5)
                                      .collect(Collectors.toList());
        System.out.println(longFruits);
        
    }
    }

