
import java.util.Arrays;

public class PrintElements {
    public static void main(String[] args) {

        int a[] = { 10, 20, 30, 40 };
        //method 1
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        //method2
        System.out.println(Arrays.toString(a));
    }
    
}
