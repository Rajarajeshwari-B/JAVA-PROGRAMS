
import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       String s=sc.nextLine();
       int n=s.length();
       String a="";
       for(int i=n-1;i>=0;i--){
        a+=s.charAt(i);
       }
       System.out.print(a);
    }
}