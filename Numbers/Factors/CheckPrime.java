import java.util.Scanner;

class CheckPrime {
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("enter the number ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        if (isPrime(n))
            System.out.println("number is prime number");
        else
            System.out.println("not prime number ");
        scan.close();
    }
    
}