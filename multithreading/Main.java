package multithreading;

public class Main {
    public static void main(String[] args){
        threads thread=new threads();
        thread.start();
        for(;;){
            System.out.println("Hello");
        }
    }
}
