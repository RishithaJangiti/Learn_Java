import java.util.*;
public class Demo{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int c=0;
        String s=sc.nextLine();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                c+=1;
            }
            else if(s.charAt(i)==')'){
                c-=1;
            }
              if (c < 0) {
                System.out.println("false");
                return;
            }
        }
        if(c==0){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}