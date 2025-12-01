import java.util.Scanner;

interface CarInterface {
    int c = 2; // final variable and cannot be changed
    default void start(){
        System.out.println("Starting the car....");
    }

    static void stop(){
        System.out.println("Stopping the car....");
    }
}

abstract class Animal{
    String name;
    abstract public void makeSound();
}

class Dog extends Animal{
    Dog(String name){
        this.name = name;
    }

    public void makeSound(){
        System.out.println("The dog " + name + " says : Woof!");
    }
}

class Cat extends Animal{
    Cat(String name){
        this.name = name;
    }

    public void makeSound(){
        System.out.println("The cat " + name + " says : Meow!");
        System.out.println("Hello world" + " " + CarInterface.c);
    }
}

class utility{
    static int cnt = 0;
    void print(){
        // int a = add(23, 25);
        System.out.println("The result is:" +cnt);
    }

    static int add(int a, int b){
        cnt++;
        return a + b;
    }

    // static method cannot access a non-static method but the inverse is true
}


public class abstraction{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String dogname = sc.nextLine();
        String catname = sc.nextLine();

        Cat c = new Cat(catname);
        Dog d = new Dog(dogname);

        c.makeSound();
        d.makeSound();

        CarInterface.stop();
        sc.close();

        System.out.println(utility.add(23, 79));
        System.out.println(utility.cnt);
    }
}