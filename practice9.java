public class practice9 {
    public static void findDuplicate(int[] arr){
        for (int i = 0; i < arr.length; i++){
            for (int j = i+1; j < arr.length; j++){

                if(arr[i] == arr[j]){
                System.out.println(arr[i]);
                break;
                }
            }
        }
    
    }
    public static void main(String[] arg){
        int arr[] = {10,20,20,30,50,48};
        findDuplicate(arr);
        
    }
}
            