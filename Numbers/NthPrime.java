public class NthPrime {
    public static void main(String[] args) {
        /* int n = 7;//value  of nth prime number 
        int count = 0;
        int num = 2;
        while (count < n) {
        
            if (isPrime(num)) {
                if (count == n - 1)
                      System.out.println(num);
        
                count++;
                num++;
            } else
        
                num++;
        
        } */

        //sir method 
        /*  int n = 4;
        int count = 0;
        int num = 2;
        while (true) {
            if (isPrime(num)) {
                count++;
                if (count == n) {
                    System.out.println(num);
                    break;
                }
            }
            num++;
        }
        
        
        }
        
        public static boolean isPrime(int num) {
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
        
        }
        } */
        int n = 7;
        int count = 0;
        int num = 2;

        while (true) {
            if (isPrime(num)) {
                count++;
                if (count == n)
                    break;
            }
            num++;
        }
        System.out.println(n + "th prime number is " + num);
    }

    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
