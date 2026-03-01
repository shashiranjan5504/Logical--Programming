public class BinToDec {
    public static void main(String[] args) {
        int bin = 11001;
        System.out.println("the decimal form of " + bin + " is " + binToDec(bin));

    }

    public static int binToDec(int bin) {
        int sum = 0;int count=0;
        while (bin > 0) {
            int digit = bin % 10;
            sum += digit *= Math.pow(2, count++);
            bin /= 10;

        }
        return sum;
    
   }
}
