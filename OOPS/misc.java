
abstract class contract{
    String name;
    int age;

    // abstract class constructor
    contract(String name, int age){
        this.name = name;
        this.age = age;
    }

    abstract void printDetails();
}


public class misc extends contract{

    misc(String name, int age){
        super(name, age);
    }

    @Override
    void printDetails(){
        String output = String.format("Name : %s Age: %d", name, age);
        System.out.println(output);
    }

    public static void main(String[] args) {
        misc m = new misc("Thomas", 21);
        m.printDetails();
    }
}