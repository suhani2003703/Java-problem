//Write a Java program to find the average of all elements present in an integer array.
// input
// arr = {10, 20, 30, 40, 50}
public class practice{
    public static int averageNumber(int[] arr){
        int sum = 0;
        for(int i = 0; i< arr.length; i++){
             sum = sum + arr[i];
        }
                   int average = sum/arr.length;

        return average;
    }
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40};
        int result = averageNumber(arr);
        System.out.println(result);
    }
}



// Check whether a number is even or odd
// Logic:
// - If a number is divisible by 2 (remainder = 0), it is Even.
// - Otherwise, it is Odd.

    