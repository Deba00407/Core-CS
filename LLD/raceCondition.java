import java.util.Random;
import java.util.concurrent.TimeUnit;

class LazyLoad {
    private int val = 0;
    private static LazyLoad lazy;

    private LazyLoad(){
        System.out.println(Thread.currentThread().getName() + " -> LazyLoad ctor called");
    }

    public void getVal(){ System.out.println(Thread.currentThread().getName() + " reads val: " + val); }

    public void setVal(int val) { 
        System.out.println(Thread.currentThread().getName() + " sets val: " + val);
        this.val = val;
    }

    // Double null check
    public static LazyLoad getInstanceOfLazyLoad(){
        if(lazy == null){
            synchronized(LazyLoad.class){
                if(lazy == null){
                    lazy = new LazyLoad();
                }
            }
        }
        System.out.println(lazy);
        return lazy;
    }
}

public class raceCondition {
    private int min = 1;
    private int max = 100;

    private class MyRunnable implements Runnable {
        @Override
        public void run() {
            LazyLoad inst = LazyLoad.getInstanceOfLazyLoad();
            int val = new Random().nextInt(max - min + 1) + min;
            inst.setVal(val);

            try {
                TimeUnit.MILLISECONDS.sleep(new Random().nextInt(200)); // short random sleep
            } catch (Exception e) {
                e.printStackTrace();
            }

            inst.getVal(); // <- read after some time to show concurrency effects
        }
    }

    public static void main(String[] args) {
        Thread threadA = new Thread(new raceCondition().new MyRunnable(), "Thread-A");
        Thread threadB = new Thread(new raceCondition().new MyRunnable(), "Thread-B");

        threadB.start();
        threadA.start();

    }
}

