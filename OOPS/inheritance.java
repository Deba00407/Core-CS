class Car{
    public String model;
    private float price;

    Car(String model, float price){
        this.model = model;
        this.price = price;
    }

    void printCarDetails(){
        System.out.println("Model: " +model);
        System.out.println("Price: " +price);
    }

    static void greet(){
        System.out.println("Hello from Car");
    }
}

class BMW extends Car{
    BMW(){
        super("M3 Coupe", 200000);
    }

    // @Override
    // void greet(){
    //     super.greet();
    //     System.out.println("Hello from " +this.model);
    // }
}


public class inheritance {
    public static void main(String[] args) {
        BMW car1 = new BMW();
        Car.greet();
        System.out.println("Model is:" + car1.model);
    }
}
