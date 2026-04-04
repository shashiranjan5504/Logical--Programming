import java.util.Arrays;
public class example {
    public static void main(String[] args) {
        // int a[] = { 10, 15, 20 };
        int a[] = { 11, 15, 20 };
        System.out.println(Arrays.toString(replaceArray(a)));
    }

    public static int[] replaceArray(int a[]) {
        for (int i = 0; i < a.length; i++) {
            a[i] = nextPrime(a[i]);
        }
        return a;

    }

    public static int nextPrime(int n) {
        if (isPrime(n))
            return n;
       /*  while (!isPrime(n))
           n++;
       return n; */
       while (true) {
           //n = n + 1;
           if(isPrime(n))
               return n;
           n++;
        }

    }
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
        
    }
}
