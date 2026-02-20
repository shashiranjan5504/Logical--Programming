import java.util.Scanner;
public class ArmstrongNum {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        if (isArmstrong(n))
            System.out.println("Armstrong Number ");
        else 
            System.out.println("Not Armstrong");
        
    }

    public static boolean isArmstrong(int n) {
        int count = countDigit(n);
        int temp=n;
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum = sum + power(digit, count);
            n = n / 10;

        }
        return sum == temp;

    }

    public static int countDigit(int n) {
        int count = 0;
        while (n > 0) {
            
            count++;
            n=n/10;

        }
        return count;

    }

    public static int power(int n, int count) {
        int power = 1;
        for (int i = 1; i <= count; i++) {
            power = power * n;
        }
        return power;
    }
    
    
    
}
