package ARRAYS;

public class SERACHINGtheValue {
static  boolean findtarget(int arr[], int target){
    int size = arr.length;
    for(int i =0; i< size; i++){
        if(arr[i] == target){
            return true;
        }
    }
    return false;
}
    
    public static void main(String[] args) {
        int[]array = {10,54,68,644,59,66};
        System.out.println(findtarget(array, 52 + 2));
    }
}
