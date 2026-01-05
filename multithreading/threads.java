package multithreading;

public class threads extends Thread {
    @Override
    public void run(){
        for(;;){
            System.out.println("world");
        }
    }
}
