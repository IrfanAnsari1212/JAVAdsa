package ARRAYS;

public class AverageOfArray {

    static double getaverage(int[] arr){
        double sum =0;
        for(int i : arr){
            sum += i;
        }
        int size = arr.length;
        double avg = sum / size;
        return avg;
    }
   public static void main(String[] args) {
    int []arr={10,12,55,75,4};
    System.out.println(getaverage(arr));
   } 
}
