import java.util.Scanner;
class Hash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        long a[]=new long[n];
        long res=0;
        for(int i=0;i<n;i++)
            {
                a[i]=sc.nextLong();
                res+=a[i];
            }      
        System.out.println(res);
    }
}