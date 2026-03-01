class AutomorphicNum {
    public static void main(String[] args) {
        int n = 123;
        int cd = CountDigit(n);
       
        int square = n * n;
        int power=(int)Math.pow(10,cd);

        
       

        
        if(square%power==n)
            System.out.println("Automorphic num");
        else {
            System.out.println("Not Automorphic Num");
        }

    }

    public static int CountDigit(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }
}