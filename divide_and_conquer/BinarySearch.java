package divide_and_conquer;
import java.util.*;
class BinarySearch{
    public static int binarySearch(int[] arr,int target,int size){
        int left=0,right=size-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(target==arr[mid])return mid;
            if(target<arr[mid]){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size;
        System.out.println("Enter the size of the arr: ");
        size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the elements: ");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("target: ");
        int target=sc.nextInt();
        sc.close();
        System.out.println(BinarySearch.binarySearch(arr,target,size));
    }
}