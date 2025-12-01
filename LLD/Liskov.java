import java.util.Scanner;

class Human{
    String name;
    Human(String name){ this.name = name;}

    void printDetails(){
        System.out.println("Name is:" +name);
    }
}

class Student extends Human{
    String school;
    int currentClass;

    Student(String name, String school, int currentClass){
        super(name);
        this.school = school;
        this.currentClass = currentClass;
    }

    @Override
    void printDetails(){
        String result = String.format("Name: %s \nSchool: %s \nCurrent Class: %d", name, school, currentClass);

        System.out.println(result);
    }
}


class Liskov{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        Human s1 = new Student(name, "DAV", 12);
        s1.printDetails();

        sc.close();
    }
}