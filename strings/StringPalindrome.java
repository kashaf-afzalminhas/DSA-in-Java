package strings;
import java.util.*;
class StringPalindrome{
    public static Boolean checkPalindrome(String str){
        ReverseString obj = new ReverseString();
        String Reversed = obj.Reverse(str);

        return str.equals(Reversed);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string to check if it is a palindrome:");
        String str=sc.nextLine();
        System.out.println(checkPalindrome(str));
        sc.close();
    }
}