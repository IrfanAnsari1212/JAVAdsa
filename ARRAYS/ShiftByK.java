package ARRAYS;
import java.util.*;

public class ShiftByK {


    static  void shiftByK(int[]arr, int k){
        if(arr == null || arr.length <=1){
            return;
        }

        int n = arr.length;
        k = k%n;

        if(k <0){
            k +=n;
        }

        if(k == 0){
        return;
        }



        // copy the last k element into  the temp

        int[]temp = new int[k];

        for(int i =0; i<k; i++){
            temp[i] = arr[n-k +i];
        }

        // shift the first (n-k) elements right by k positions

        for(int i = n-1; i>=k; i--){
            arr[i] = arr[i-k];
        }


        // copy the k saved element into the original array   ( in front)

        for(int i = 0; i<k; i++){
            arr[i] = temp[i];
        }

         
    }
    public static void main(String[] args) {
        int arr[] ={10,154,26,225,12356,124,22};
        shiftByK(arr, 3);

        System.out.println(Arrays.toString(arr));
    }
}