import java.util.*;
public class practice10{
    public static void removeDuplicate(int[] arr){
        HashSet <Integer> set = new HashSet<>();
        for(int i=0; i < arr.length; i++){
            if(set.add(arr[i])){
                System.out.println(arr[i]);
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {10, 10,20,30,40};
        removeDuplicate(arr);
    }
}
