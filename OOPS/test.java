
import java.util.Scanner;

import utils.util_testing;

class contract {
    public void print() {
        System.out.println("Hello from the first class!!!");
    };

    protected void demo(){
        System.out.println("This function is protected in super class");
    }

    static void test(){
        System.out.println("Testing static methods access");
    }
}

class A extends contract {
    public void print() {
        System.out.println("Hello from A!!");
    }
}

class B extends contract {
    public void print() {
        System.out.println("Hello from B!!");
    }
}

interface Animal {
    void displayDetails();
}

class Human implements Animal {
    public String movement;
    public String eatingHabits;
    int limbs;

    Human(String move, String eat, int limbs) {
        this.eatingHabits = eat;
        this.movement = move;
        this.limbs = limbs;
    }

    @Override
    public void displayDetails() {
        String details = String.format(
            "Movement: %s%nEating Habits: %s%nLimbs: %d",
            movement, eatingHabits, limbs
        );
        
        System.out.println(details);
    };
}



public class test {
    public static void main(String[] args) {
        // contract c = new A();
        // ((contract) c).print(); // print in A is triggered
        // c.print(); // print in A is triggered

        // c.demo();

        // Human h1 = new Human("walking", "eats both plants as well as meat", 4);
        // h1.displayDetails();

        // System.out.println("I am printing from the test.java file");
        // util_testing.main(null);

        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();

        try {
            if(input == 0) throw new Exception("You tried to divide by 0!!");
            int result = 10/input;
            System.out.println("Result: " +result);
        } catch (Exception e) {
            System.err.println("Error occured: " +e.getMessage());
        }
    }
}
