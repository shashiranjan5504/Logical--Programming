public class Pallindrome {
    public static void main(String[] args) {
        int sum = 0;int count=0;
        for (int i = 1; i <= 1000; i++) {
            if (isPallindrome(i)){
                System.out.println(i);
                sum = sum + i;
                count++;
            }
                
        }
        System.out.println(sum);
        System.out.println(count);

        
    }

    public static boolean isPallindrome(int n) {
        int temp = n;
        int rev = 0;
        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        return temp == rev;
    }
}


