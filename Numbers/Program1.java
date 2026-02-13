
//create a program to find the divisor of a given number 

class Program1 {
    public static void main(String[] args) {
        int n = 28;
        for (int i = 1; i <= n; i++) {
            if (n%i==0)
                System.out.println(i);
        }
    }
}