public class practice3{
    public static int smallestElement(int[] arr){
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        int arr[] = {23, 10, 5, 37, 7};
        int result = smallestElement(arr);
        System.out.println(result);
    }
}
    