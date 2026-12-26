package ARRAYS;
import  java.util.*;
public class ShiftByOne {

    static void shiftByOne(int[] arr){

        if(arr == null || arr.length <=1){
            return;
         }
        int n = arr.length;
        int temp = arr[n-1];
        // shift all element by 1 --> right side
        for(int i = n-1; i>0; i--){
            arr[i] = arr[i-1];

        }
        
        //abhi tak arr[10,12,14,15]  --> arr[10,12,14] ho gya hoga 
        


  // temp ki value 0 index pe 
  arr[0] = temp;
    }
    public static void main(String[] args) {
        int arr[] ={10,12,14,45};
    
        shiftByOne(arr);
        System.out.println(Arrays.toString(arr));
    }
}
