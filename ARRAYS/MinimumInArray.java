package ARRAYS;

public class MinimumInArray {
    public static void main(String[] args) {
        int arr[]={3,2,5,6,4,8};

        int n = arr.length;
        int minValue = arr[0];

        for (int i = 0; i<= n-i; i++){
            if(arr[i] < minValue){
                minValue= arr[i];
            }
        }
         System.out.println(minValue);
    }
}
