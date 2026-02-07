import java.util.*;
public class thread1 extends Thread {
    @Override
    public void run(){
        for(int i = 0;i<5;i++ ){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
           System.out.println(e);
        }
        System.out.println("running");
    }

    }
        public static void main(String[] args) throws InterruptedException {
            thread1 t = new thread1();
            System.out.println(t.getState());
            t.start();
            System.out.println(t.getState());
            Thread.sleep(100);
            System.out.println(t.getState());
            t.join();
            System.out.println(t.getState());
            
        }
}
