
import java.util.Scanner;
class Candle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();

        int l=0,s=0;
        for(int i=0;i<n;i++){
        if(a[i]>l){
            l=a[i];
            s=1;
        }
          else  if(a[i]==l){
                s++;
        }
        }
        System.out.println(s);
    }
}