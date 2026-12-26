package ARRAYS;

public class Reverse {

    static void revrseArray(int arr[]){
        int n = arr.length;
        int i = 0;
        int j = n-1;

        while (i <= j) {
            // swaping 
            int temp = arr[i];
            arr[i]= arr[j];
            arr[j] = temp;

            i++;
            j--;
            
        }
        for(int k : arr){
            System.out.println(k);
        }
    }
    public static void main(String[] args) {
        int [] arr = {10,56,14,23};
        revrseArray(arr);
    }
}
