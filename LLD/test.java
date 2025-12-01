import java.io.IOException;

@FunctionalInterface // required to use lambda functions
interface addTwo{
    int add(int i);
}

class CustomException extends Exception{
    CustomException(String msg){
        super(msg);
    }
}

class Calculator{
    int val1, val2;

    Calculator(int val1, int val2){
        this.val1 = val1;
        this.val2 = val2;
    }


    float divide() throws CustomException{
        if(val2 != 0) return (float)val1/val2;

        throw new CustomException("Division by zero attempted");
    }
}


public class test {
    public static void main(String[] args) {
        // int arr[] = {3, 11, -3, 1, 7};

        // addTwo A = e -> e + 2;

        // for(int i = 0; i < arr.length; i++){
        //     arr[i] = A.add(arr[i]);
        // }

        // for(int e : arr) System.out.print(e + " ");

        // Calculator c = new Calculator(3, 7);
        // try {
        //     double res = c.divide();
        //     System.out.println("Result is: "+res);
        // } catch (CustomException e) {
        //     System.out.println("Error occured: " + e.getMessage());
        //     System.exit(1); // exit the program
        // }


        // System.out.println("Program reached EOF");


        try {
            int n = (int)System.in.read();
            System.out.println("the number entered is: " +n);
        } catch (IOException e) {
            System.out.println("Error occured: " + e.getMessage());
        }

    }
}
