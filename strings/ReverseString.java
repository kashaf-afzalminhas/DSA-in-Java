package strings;
import java.util.*;
class ReverseString{
    public String Reverse(String string){
        char[] ch=new char[string.length()];
        for(int i=0;i<string.length();i++){
            ch[i]=string.charAt(i);
        }
        String reversed="";
        for(int i=ch.length-1;i>=0;i--){
            reversed=reversed+ch[i];
        }
        System.out.println("Reversed String: "+reversed);
        return reversed;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        ReverseString obj=new ReverseString();
        obj.Reverse(str);
        sc.close();
    }
}

