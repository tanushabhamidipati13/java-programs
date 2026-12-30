// Online Java Compiler (Editor)

import java.util.Scanner;
class diagDiff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[][]=new int[n][n];
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                arr[i][j]=sc.nextInt();
        int prim_d=0, sec_d=0;
       for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
        if(i==j)
            prim_d+=arr[i][j];
        if(i+j==n-1)
            sec_d+=arr[i][j];
       }
    }
        int r=prim_d - sec_d;
        System.out.println(r);
    }
}