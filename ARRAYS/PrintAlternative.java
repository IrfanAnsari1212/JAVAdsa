package ARRAYS;

import java.util.Arrays;

public class PrintAlternative {

    public static void printAlternative(int[] arr) {
       
        if (arr.length == 0||arr == null ) {
            return;
        }
         int n = arr.length;
        int i = 0;
        int j = n - 1;

        if(arr.length ==1){
            return;
        }

        while (i <= j) {
            if (i == j) {
                System.out.println(arr[i]);
                return;
            } else {
                // i< j

                System.out.println(arr[i]);
                i++;
                System.out.println(arr[j]);
                j--;
            }
        }

    }

    public static void main(String[] args) {
    int []arr ={40,125,15,56,14,56,14,11};
    printAlternative(arr);
    System.out.println(Arrays.toString(arr));
    }
}
