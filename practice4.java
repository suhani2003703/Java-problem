public class practice4{
    public static int secondLargest(int[] arr){
        int largestNumber = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largestNumber){
                secondLargest = largestNumber;
                largestNumber = arr[i];
            }
            else if(arr[i] > secondLargest && arr[i] != largestNumber){
                secondLargest = arr[i];
            }
        } 
        return secondLargest;
    }
    public static void main(String[] args) {
        int arr[] = {10,34,5,35,74};
        int result = secondLargest(arr);
        System.out.println(result);
    }
}
    