package ARRAYS;
import  java.util.*;
public class ModOfArray {

    static int getMod(int arr[]){
        HashMap<Integer, Integer> freq = new HashMap<>();


        for(int num : arr){
            freq.put(num, freq.getOrDefault(num, 0) +1);
        }

        int maxfreq = -1;
        int maxFrewkey = -1;
        for(int key: freq.keySet()){
            int currentKey=key;
            int currentKeyfreq = freq.get(key);

            if(currentKeyfreq > maxfreq){
                maxfreq = currentKeyfreq;
                maxFrewkey = currentKey;
            }
        }
        return maxFrewkey;
    }





    public static void main(String[] args) {
        int arr [] = {10,12,10,45,12,14,78,96,54,25,63,25,21,21,25,44,1,2,2,2,5,5,6,6,8,8,8,7};
        int getAns = getMod(arr);
        System.out.println(getAns);
    }
    
}
