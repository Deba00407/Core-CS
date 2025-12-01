import java.util.Scanner;

public class exceptionHandling {

    public int divide(int a, int b) throws Exception {
        try {
            int result = a / b;
            return result;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        sc.close();

        exceptionHandling obj = new exceptionHandling();

        try {
            int res = obj.divide(a, b);
            System.out.println(res);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
