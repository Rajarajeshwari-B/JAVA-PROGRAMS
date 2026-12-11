import java.util.*;
class Pyra{
    public static void main(String[] args){
        int n=3;
        int m=2*n-1;
        for(int i=0;i<=m;i++){
            System.out.println();
            for(int j=0;j<=m;j++){
                int val=Math.min(Math.min(i,j),Math.min(m-1-i,m-1-j));
                System.out.print(val);
            }
        }
    }
}