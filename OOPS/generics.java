import java.util.List;
import java.util.ArrayList;

// Generic class
class Generic<T> {
    // Generic method
    public <G> void print(G val) {
        System.out.println("The value received was: " + val);
    }

    // bounded generic
    public <V extends Number> void addition(V a, V b) {
        int res = a.intValue() + b.intValue();
        System.out.println("The result is: " + res);
    }

    // upper bounded generic -> read only(can write null)
    public static void readList(List<? extends Number> list) {
        for (Number num : list) {
            System.out.println(num);
        }
        
        // list.add(null); // allowed
        // list.add(10); // not allowed
    }

    // lower bounded generic -> write only, cannot store or read(can read as object)
    public static void addToList(List<? super Number> list, int a) {
        list.add(a);

        // for(Number num : list){
        // System.out.println(num);
        // }   // not allowed

        // for(Object ob : list){
        //     System.out.println(ob);
        // }  // allowed

        // System.out.println(list.get(0)); // allowed
    }
}

public class generics {
    public static void main(String[] args) {
        Generic<String> gen = new Generic<>();
        gen.print("Debanjan");

        Generic<Integer> gen2 = new Generic<>();
        gen2.print(100);

        gen.addition(23, 45);

        ArrayList<Number> list = new ArrayList<Number>();
        int[] arr = { 45, 78, 9, 16, 10 };
        for (int a : arr) {
            Generic.addToList(list, a);
        }

        System.out.println();

        Generic.readList(list);

        System.out.println();

        // Raw types
        
        // ArrayList ls = new ArrayList<>();
        // ls.add(12);
        // ls.add("Debanjan");
        // ls.add(1.989);

        // for (Object ob : ls) {
        //     System.out.println(ob);
        // }

    }
}
