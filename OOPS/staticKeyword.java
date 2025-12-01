
class Experiment{
    static int count = 0;
    String name;

    Experiment(String name){
        this.name = name;
        count += 1;
    }

    static int getCount(){
        return count;
    }
}

public class staticKeyword {
    public static void main(String[] args) {
        Experiment obj1 = new Experiment("Thomas");
        Experiment obj2 = new Experiment("Suzie");
        
        System.out.println(obj1.getCount()); // prints 2
        System.out.println(obj2.getCount()); // prints 2
        System.out.println(obj1.getCount());
    }
}
