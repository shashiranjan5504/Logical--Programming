

import java.util.Scanner;

public class SumFactor {
    public static void main(String[] args) {
        System.out.println("enter the number ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0)
                sum = sum + i;
        }
        sum += n;
        System.out.println("Sum of all divisors " + sum);
        scan.close();

    }
    
    
}
