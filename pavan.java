import java.io.*;
import java.util.*;
class pavan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[]=new int[3];
        for(int i=0;i<3;i++)
            a[i]=sc.nextInt();
        int b[]=new int[3];
        for(int i=0;i<3;i++)
            b[i]=sc.nextInt();
        int i=0;
       int a_point=0,b_point=0;
        while(i<3){
        if(a[i]>b[i])
            a_point++;
            
        if(a[i]<b[i])
            b_point++;

           
        
 i++;
        }
        System.out.println(a_point+"  "+b_point);
    }
}