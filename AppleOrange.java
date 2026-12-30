

import java.util.Scanner;
class AppleOrange{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int s=sc.nextInt(),t=sc.nextInt();
        int n=sc.nextInt(), m=sc.nextInt();
        int a=sc.nextInt(),b=sc.nextInt();
    int apple[]=new int[m];
        int appleCount=0;
        for(int i=0;i<m;i++){
        apple[i]=sc.nextInt()+a;
        if(apple[i]>=s && apple[i]<=t )
                   appleCount++;
        }
    int orange[]=new int[n];
        int orangeCount=0;
        for(int i=0;i<n;i++){
            orange[i]=sc.nextInt()+b;
        if(orange[i]>=s && orange[i]<=t )
                   orangeCount++;
            }
        System.out.println(appleCount+" "+orangeCount);
    }
}