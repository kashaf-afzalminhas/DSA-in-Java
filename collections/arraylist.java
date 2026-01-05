package collections;
import java.util.*;
public class arraylist {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();//mutable list
    list.add(10);
    list.add(20);
    list.add(30);
    list.add(40);
    list.add(50);
    list.add(60);
    list.add(70);
    list.remove(1);
    System.out.println(list);
    try{
    List<Integer> immutable=Collections.unmodifiableList(list);//immutable list
    System.out.println(immutable);
    immutable.removeLast(); //gives unsupportedoperation exception
    }
    catch(Exception e){
        System.out.println("error occurred");
    }
    for(int i=0;i<list.size();i++){

    }
    for(Integer it:list){
        System.out.println(it);
    }
    Iterator<Integer> it=list.iterator();
        System.out.println(it);
    }
}
