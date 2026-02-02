import java.util.Vector;
class StreamDemo4{

    public static void main(String args[]) {
        
        Vector<Integer> vec = new Vector<Integer>();

        vec.add(20);
        vec.add(25);
        vec.add(10);
        vec.add(15);        
        vec.add(5);

        vec.stream().sorted().forEach(i->System.out.println(i));


    }
    
}