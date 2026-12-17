public class practice6{
    public static int sumElement(int[]num){
        int total = 0;
        for(int i = 0; i<num.length; i++){
            total = total + num[i];
        }
        return total;
    }
    public static void main(String[] args) {
        int num[] = {23,56,22,35,10};
        int result = sumElement(num);
        System.out.println(result);
    }
}

    