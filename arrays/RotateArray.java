package arrays;
import java.util.*;

class RotateArray {
    static int[] rotate(int d, int[] arr){
        if(d==arr.length){
            return arr;
        }
        else{
            if(d>arr.length){
                d=d%arr.length;
            }
            int[] aux=new int[arr.length];
            int j=0;
            for(int i=arr.length-d;i<arr.length;i++){
                aux[j++]=arr[i];
            }
            for(int i=0;i<arr.length-d;i++){
                aux[j++]=arr[i];
            }
            return aux;
        }
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int d, size ;
        System.out.print("Enter the size:");
        size=obj.nextInt();
        int[] arr= new int[size];
        System.out.print("Enter the elements: ");
        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt();
        }
        System.out.print("Enter the elements to rotate: ");
        d=obj.nextInt();
        arr=rotate(d,arr);
        obj.close();
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
    }
}