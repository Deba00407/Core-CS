import java.util.*;

class OuterClass{
    static int v = 25;
    private String name = "Outerclass";

    // static nested class -> can access static variables of outer class directly
    static class InnerClass{
        void greet(){
            System.out.println("Hello from nested static inner class " +v);
        }
    }

    // non-static nested class -> tied to an instance of the outer class
    class NonStaticInnerClass{
        void print(){
            System.out.println("Good morning " +name);
        }
    }

    // local inner class -> can only access effective const variables of the method
    public void hello(){
        final String localName = "LocalInnerClass";

        class LocalInnerClass{
            public void greet(){
                System.out.println("Hello from " +localName);
                System.out.println("Hello " +name);
            }
        }

        LocalInnerClass inner = new LocalInnerClass();
        inner.greet();
    }

    // to access the functions of the nested static class
    public void greetFromOuter(){
        InnerClass c = new InnerClass();
        c.greet();
    }
}


interface Test{
    public void start();
    public void end();
}

public class innerClasses {
    public static void main(String[] args) {
        OuterClass.InnerClass s1 = new OuterClass.InnerClass();
        s1.greet();


        // Have to go through an instance of the outerclass to access the contents of a inner non-static class
        OuterClass outer = new OuterClass();
        OuterClass.NonStaticInnerClass nonStaticInner = outer.new NonStaticInnerClass();
        nonStaticInner.print();

        // local inner class
        outer.hello();


        // anonymous inner class -> no separate class definition, one-time use
        Test test1 = new Test(){
            public void start(){
                System.out.println("Exam has started");
            }

            public void end(){
                System.out.println("Exam has ended");
            }
        };

        test1.start();

        Timer timer = new Timer();

        timer.schedule(new TimerTask(){
            public void run(){
                test1.end();
                timer.cancel();
            }
        }, 3000);

    }
}
