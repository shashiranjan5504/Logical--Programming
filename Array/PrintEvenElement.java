

public class PrintEvenElement {
    public static void main(String[] args) {
        int a[] = { 10, 13, 30, 25, 50 };
        int sum = 0;
        for (int num : a) {
            if (num % 2 != 0)
                sum += num;
        }
        System.out.println(sum);
    }
}
