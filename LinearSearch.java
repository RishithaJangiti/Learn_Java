import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target;
        target=sc.nextInt();
        System.out.println("target:"+target);
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                System.out.println("Element  found");
            }
        }
        
        System.out.println("Element not found");
        
    }
}