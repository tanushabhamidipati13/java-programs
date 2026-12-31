
import java.util.Scanner;
class grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int x=n;
        if(n<38)
            System.out.println("fail");
        else {
                int r=((n/5)+1)*5;
            if(r-n<3)
                x=r;
        }
        System.out.println(x);
    }
}