public class practice5{
    public static int secondSmallestElement(int[] num){
        int smallestElement = Integer.MAX_VALUE;
        int secondSmallestElement = Integer.MAX_VALUE;
        for(int i = 0; i<num.length; i++){
            if(num[i] < smallestElement){
                secondSmallestElement = smallestElement;
                smallestElement = num[i];
            }else if(num[i] < secondSmallestElement && num[i] != smallestElement ){
                secondSmallestElement = num[i];
            }
        }
        return secondSmallestElement;
    }
    public static void main(String[] args) {
        int num[] = {12,5,78,66,45};
        int result = secondSmallestElement(num);
        System.out.println(result);
    }
}
    