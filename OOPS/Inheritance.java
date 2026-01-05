package OOPS;
import java.util.*;

class Inheritance{
    public static int fun(){
        //int, float, bool, char//primitive datatypes
        //Integer, Float, Boolean, Character//non-primitive datatypes
        //int a=10;
        int a;
        try (Scanner sc = new Scanner(System.in)) {
            a = sc.nextInt();
        }
        Integer b = a;

        System.out.println(b);
        return b;

        
        
    }
}
class A extends Inheritance{
    public void display() {
        int a=fun();
    
        System.out.println("Display method in class A"+a);
    }
}

