import java.util.*;
public class optimal_largest{
    public static void main(String[] args){
        int[] arr={3,1,4,5,2};
        int largest =arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){    
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
}
