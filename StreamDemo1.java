import java.util.ArrayList;

class StreamDemo1 {

    public static void main(String args[]) {

        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }

        for (Integer i : list) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

    }

}