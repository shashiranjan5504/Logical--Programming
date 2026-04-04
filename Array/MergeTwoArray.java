import java.util.Arrays;

public class MergeTwoArray {
    public static void main(String[] args) {
        int a[] = { 10, 20, 30, 40 };
        int b[] = { 100, 200, 300, 400 };
     /*    int[] c = mergeTwoArray(a, b);
        /* for (int ele : c) {
            System.out.print(ele+" " );
        } */
    // System.out.println(Arrays.toString(c)); // This prints the output  */
       System.out.println(Arrays.toString(mergeTwoArray2(a, b)));
    }

    public static int[] mergeTwoArray(int[] a, int[] b) {
        int size = a.length + b.length;
        int[] c = new int[size];
        for (int i = 0; i < c.length; i++) {
            if (i < a.length)
                c[i] = a[i];
            else {

                c[i] = b[i - a.length];
            }

        }
        return c;

    }

    public static int[] mergeTwoArray2(int[] a, int[] b) {
        int[] c = new int[a.length + b.length];
        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];

        }
        for (int i = 0; i < b.length; i++) {
            c[a.length + i] = b[i];
        }
        return c;
    }
    
}
