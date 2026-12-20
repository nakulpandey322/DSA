import java.util.*;
public class secondsmallest_optimal{
  public static void main(String[] args){
    int[] arr={14,66,89,74,34};
    int smallest=arr[0];
    int secondsmallest=-1;
    for(int i=0;i<arr.length;i++){
      if(arr[i]<smallest){
        secondsmallest=smallest;
        smallest=arr[i];
      }
      else if(arr[i]>smallest && arr[i]<secondsmallest){
        secondsmallest=arr[i];
      }
    }
    System.out.println(secondsmallest);
  }
}
