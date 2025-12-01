
interface SingletonInterface {
    public void run();
    public void submit();
}

// Eager loading
// class JudgeAnalytics implements SingletonInterface{

//     private int runCnt = 0;
//     private int submitCnt = 0;

//     private final static JudgeAnalytics jA = new JudgeAnalytics();

//     private JudgeAnalytics(){}

//     public static JudgeAnalytics getInstance(){
//         return jA;
//     }

//     public void run(){
//         jA.runCnt += 1;
//     }
//     public void submit(){
//         jA.submitCnt += 1;
//     }

//     public void printValues(){
//         System.out.println("Run count: " + jA.runCnt);
//         System.out.println("Submit count: " + jA.submitCnt);
//     }
// }

// Lazy loading
class JudgeAnalytics implements SingletonInterface{

    private int runCnt = 0;
    private int submitCnt = 0;

    private static JudgeAnalytics jA;

    private JudgeAnalytics(){}

    public static synchronized JudgeAnalytics getInstance(){
        if(jA == null){
            jA = new JudgeAnalytics();
        }

        return jA;
    }

    public void run(){
        jA.runCnt += 1;
    }
    public void submit(){
        jA.submitCnt += 1;
    }

    public void printValues(){
        System.out.println("Run count: " + jA.runCnt);
        System.out.println("Submit count: " + jA.submitCnt);
    }
}


public class Singleton {
    public static void main(String[] args) {
        JudgeAnalytics jn1 = JudgeAnalytics.getInstance();
        JudgeAnalytics jn2 = JudgeAnalytics.getInstance();

        jn1.run();
        jn1.submit();

        System.out.println(jn1);
        System.out.println(jn2);
    }
}
