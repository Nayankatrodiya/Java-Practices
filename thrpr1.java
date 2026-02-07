import java.util.*;
public class thrpr1 extends Thread{
    public thrpr1(String name){
        super(name);
    }
    @Override
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName()+" is running ");
            Thread.yield(); // it's give a chance to both thread
        }
        // try{
        // Thread.sleep(2000);
        // System.out.println("Thread is running...");
        // }catch(InterruptedException e){ 
        //     System.out.println("Thread Interrupted:"+e);
        // }
    }
    public static void main(String[] args) throws InterruptedException{
        thrpr1 th = new thrpr1("th1");
        thrpr1 th1 = new thrpr1("th2");
        th.start();
        th1.start();     // its can start thread
        th.interrupt();  // it's throws the exeption

    }
}
