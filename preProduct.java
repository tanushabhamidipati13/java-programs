import java.util.Scanner;
class preProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        long res=1;
        for(int i=0;i<n;i++)
            {
                int s=sc.nextInt();
                res*=s;
            }      
        System.out.println(res);
    }
}