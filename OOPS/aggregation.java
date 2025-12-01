
class Department{
    private String name;
    private String id;

    Department(String name, String id){
        this.id = id;
        this.name = name;
    }

    public void displayDetails(){
        System.out.println("Department Name: " + name);
        System.out.println("Department Id: " + id);
    }
}

class Employee{
    private String name;
    private int id;
    private Department department;

    Employee(String name, int id, Department department){
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public void displayDetails(){
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Id: " + id);
        department.displayDetails();
    }
}

public class aggregation {
    public static void main(String[] args) {
        Department dept = new Department("Software Engineering", "SWE1209");

        Employee employee = new Employee("Debanjan Chakraborty", 8017, dept);

        employee.displayDetails();
    }
}
