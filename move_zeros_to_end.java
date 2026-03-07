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
       
        for(int i=0;i<n;i++){
            if(a[i]!=0){
                a[j]=a[i];
                j+=1;
                
            }
        }
        while(j<n){
            a[j]=0;
            j+=1;
        }
        for(int i=0;i<n;i++){
            System.out.println(a[i]);
        }
            
        
    }
}