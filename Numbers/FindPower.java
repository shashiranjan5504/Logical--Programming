import java.util.Scanner;

class FindPower {
    public static int power(int n, int p) {
        int pow = 1;
        for (int i = 1; i <= p; i++) {//here  the iteration will start from i=1 not i=2
            pow = pow * n;
        }
        return pow;

    }
    public static void main(String[] args) {
        System.out.println("enter the number ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        System.out.println("enter the power value ");
        int p= scan.nextInt();
        System.out.println("n to the power of p is " + power(n, p));
        scan.close();
    }
    
}