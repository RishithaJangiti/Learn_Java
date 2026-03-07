// second largest number if the max number repeated then by sorting after returning a[-2] it gives max number we follow this:
import java.util.*;
class Main {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in)
        
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
         int j=0;
         
        int []a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
            
        }
        Arrays.sort(a);
        int m=a[n-1];
        for(int i=n-1;i>=0;i--){
            if(a[i]!=m){
                System.out.println(a[i]);
                break;
            }
        }
            }
        }
