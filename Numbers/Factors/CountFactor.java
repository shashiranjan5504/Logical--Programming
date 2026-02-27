import java.util.Scanner;

public class CountFactor {
    public static void main(String[] args) {
        System.out.println("enter the number ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int count=0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0)
                count++;
        }
        count++;
        
        System.out.println("number of divisors: " + count );
        scan.close();

    }
}
