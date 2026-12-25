package ARRAYS;

public class MulByTen {

    static  int[] mulByten(int[] arr){
        int size = arr.length;
        int newArray[] = new int[size];
        for(int i=0; i<size; i++){
            int element = arr[i];
            int newElement = element * 10;
            newArray[i]= newElement;

        }

        return newArray;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,6,5,4,7,8,9};
        int ans[]= mulByten(arr);
        System.out.println("Printing answer array");
        for(int i : ans){
            System.out.println(i);
        }
        
    }
}
