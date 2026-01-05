package arrays;
import java.util.*;
class FindDuplicate{
    static void findDuplicate(int[] arr){
        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                System.out.print(arr[i]);
                i++;
            }
        }
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int[] arr=new int[10];
        for(int i=0;i<arr.length;i++){
            arr[i]=obj.nextInt();
        }
        obj.close();
        findDuplicate(arr);
    }
}