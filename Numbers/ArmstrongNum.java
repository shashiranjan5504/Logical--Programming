import java.util.Scanner;
public class ArmstrongNum {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        if (n <=0)
            System.out.println("not Armstrong Number ");
        else if (isArmstrong(n))
            /* if (n <= 0)
            System.out.println("not Armstrong Number ");
            
            if (isArmstrong(n))
            System.out.println("Armstrong Number ");
            else 
            System.out.println("Not Armstrong Number");
            ❗ What happens here?
            
            If user enters -153
                Output will be:
            
                not Armstrong Number
                Not Armstrong Number  
                so use if else ladder statement           */
            System.out.println("Armstrong Number ");
        else 
            System.out.println("Not Armstrong Number");
        scan.close();
        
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
