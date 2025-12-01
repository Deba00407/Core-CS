
class Id{
    public String id;
    Id(String id){
        this.id = id + "U198E";
    }
}

class Student implements Cloneable{
    String name;
    int standard;
    Id studentId;
    String mailAddress;

    Student(String name, int standard, Id studentId, String mailAddress){
        this.name = name;
        this.standard = standard;
        this.studentId = studentId;
        this.mailAddress = mailAddress;
    }

    public void displayDetails(){
        System.out.println("Name : " +name);
        System.out.println("Standard : " +standard);
        System.out.println("Mail Address : " +mailAddress);
        System.out.println("Student Id : " +studentId.id);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}


public class objectCloning {
    public static void main(String[] args) throws CloneNotSupportedException{
        Student s1 = new Student("Debanjan Chakraborty", 10, new Id("23789"), "debanjanc@gmail.com");

        Student s2 = (Student) s1.clone();

        s1.displayDetails();
        System.out.println();
        s2.displayDetails();

        s1.studentId.id = "23E80015";

        // changes the student id for both the objects as the student id is copied as a references, and any change directly changes the class attribute -> Shallow clone

        // To make a deep clone, also create a clone of the student id for each object of the Student class -> Deep Clone

        System.out.println();


        s1.displayDetails();
        System.out.println();
        s2.displayDetails();
    }
}
