import java.util.*;
public class thrpr2 {
    private volatile int counter = 0;
    public void increment(){
        counter++;
    }
    public int getCounter(){
        return counter;
    }
    public static void main(String[] args) throws InterruptedException {
        thrpr2 th = new thrpr2();
        Thread t1 = new Thread(()->{
            for(int i=0;i<1000;i++){
                th.increment();
            }

        });
        Thread t2 = new Thread(()->{
            for(int i =0;i<1000;i++){
                th.increment();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(th.getCounter());
    }
}
