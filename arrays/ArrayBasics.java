package arrays;
import java.util.*;

class ArrayBasics {
    static void ty11() {
        //initializing and declaring at the same time
        int[] arr=new int[]{1,2,3,4,5,6,7};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }

    static void ty12() {
        //declaring a memory block of size 10 and then initializing it later
        int[] arr=new int[10];
        for(int i=0;i<10;i++){
            arr[i] = i;
            System.out.print(arr[i] + " ");
        }
    }

    static void ty21() {
        //using arraylist
        ArrayList<Integer> arr = new ArrayList<Integer>(2);
        arr.add(1);
        arr.add(2);
        arr.add(3);
        System.out.println(arr.get(2)+" "+arr.size());
        //using Iterator to iterate throughout the arraylist
        Iterator<Integer> it=arr.iterator();
        while(it.hasNext()){
            System.out.print(it.next()+" ");
        }
    }

    public static void main(String[] args) {
        int ch;
        Scanner obj = new Scanner(System.in);
        do {
            System.out.println("11.Static Array: Type 1\n12.Static Array: Type 2\n21:Dynamic Array");
            ch = obj.nextInt();
            switch (ch) {
                case 11:
                    ty11();
                    break;
                case 12:
                    ty12();
                    break;
                case 21:
                    ty21();
                    break;
                default:
                    System.out.println("Invalid Input");
            }
        } while (ch != 0);
        obj.close();
    }
}
