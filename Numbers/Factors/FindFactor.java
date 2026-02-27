import java.util.Scanner;

class FindFactor {
    public static void main(String[] args) {
        System.out.println("enter the number ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0)
                System.out.println(i);
        }
        System.out.println(n);
        scan.close();
            
        }    
}
