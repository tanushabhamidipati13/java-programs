import java.util.Scanner;

class jump {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt(),v1 = sc.nextInt();
        int x2 = sc.nextInt(), v2 = sc.nextInt();
        int a=x2-x1;
        int b=v1-v2;
        if (a%b==0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
