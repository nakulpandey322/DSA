import java.util.*;
public class secondlargest_optimal{
  public static void main(String[]args){
    int[] arr={};
    int largest=a[0];
    int secondlargest=-1;
    for(int i=0;i<arr.length;i++){
      if(arr[i]>largest){
        secondlargest=largest;
        largest=arr[i];        
      }
      else if(arr[i]<largest && arr[i]>>secondlargest){
        secondlargest=arr[i];
      }
    }
    System.out.println(secondlargest);
  }
}
