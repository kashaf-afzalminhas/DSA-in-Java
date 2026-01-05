package strings;
import java.util.*;
class StringBasics{
    static void basics(String string){
        //concatenate
        Scanner obj=new Scanner(System.in);
        string=string.concat(obj.nextLine());
        System.out.println(string.substring(5));
        System.out.println(string.compareTo(string));
        System.out.println(string.equals(string));
        obj.close();
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String string=obj.nextLine();
        basics(string);
        obj.close();
    }
}