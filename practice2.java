public class practice2{
    public static int largestNumber(int[] arr){
        int max =  Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[] = {34,22,67,98};
        int result = largestNumber(arr);
        System.out.println(result);
    }
}
    