import java.util.*;

class College{
    public String name;
    public String id;

    College(String name, String id){
        this.name = name;
        this.id = id;
    }
}

class University{
    ArrayList<College> colleges;
    private String name;

    University(String name){
        colleges = new ArrayList<>();
        this.name = name;
    }

    public void addCollege(String collegeName, String collegeId){
        College cl = new College(collegeName, collegeId);
        colleges.add(cl);
    }

    public void displayDetails(){
        System.out.println("University Name : " + name);
        colleges.forEach(clg -> {
            System.out.println("College Name : " + clg.name);
            System.out.println("College ID : " + clg.id);
        });
    }
}


public class composition {
    public static void main(String[] args) {
        
    }
}
