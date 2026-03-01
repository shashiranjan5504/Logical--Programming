public class SpyNum {
    public static void main(String[] args) {
        int n = 0;
        if (isSpyNum(n))
            System.out.println("Spy Num");
        else {
            System.out.println("Not Spy Num");
        }
    }

    public static boolean isSpyNum(int n) {
        int sum = 0;
        int prod = 1;
        if (n == 0)//bczz 0 is spy number . 
                return true;
        while (n > 0) {
            sum += n % 10;
            prod *= n % 10;
            n = n / 10;
        }
        return sum == prod;
    }
    
}
