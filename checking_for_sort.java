import java.util.*;
public class checking_for_sort{
    public static void main(String[] args){
        int[] arr={12,23,34,45,65,78,89};
        boolean sorted=true;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                sorted=false;
                break;
            }
        
        }
        if(sorted){
            System.out.println("The array is sorted");
        }
         else{
                System.out.println("The array is not sorted");
            }
    }
}