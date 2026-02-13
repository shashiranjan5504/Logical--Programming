//to create  the sum of  all the divisor 

class Program3 {
    public static void main(String[] args) {
        int n = 28;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0)
                sum = sum + i;

        }
        System.out.println("sum of all the divisor is "+sum);
    }   
}
