public class PrintPossSubArray {
    public static void main(String[] args) {
        int a[] = { 10, 20, 40, 30, 50 };
        for (int i = 0; i < a.length; i++) {
            int j = i;
            while (j < a.length) {
                for (int k = i; k <= j; k++) {
                    System.out.print(a[k]+" ");
                }
                System.out.println();
                j++;
            }
        }
    }
}
