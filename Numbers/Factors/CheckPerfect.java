import java.util.Scanner;

public class CheckPerfect {


    public static boolean isPerfect(int n) {
         int sum = 0;
         for (int i = 1; i <= n / 2; i++) {
             if (n % i == 0)
                 sum = sum + i;
         }
         return sum == n;
        
    }
  
    public static void main(String[] var0) {
      System.out.println("enter the number ");
      Scanner scan = new Scanner(System.in);
      int n = scan.nextInt();
       
        if (isPerfect(n))
            System.out.println("Number is perfect number");
        else {
            System.out.println("Not perfect number ");
        }
        scan.close();
    }
    
}
