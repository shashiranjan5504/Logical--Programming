import java.util.Arrays;

public class FindAllElement {
    public static void main(String[] args) {

        int a[] = { 5, 1, 7, 3, 10 };
        int max = Arrays.stream(a).max().getAsInt();
        int min = Arrays.stream(a).min().getAsInt();
        for (int i = 0; i < a.length; i++) {
            if (isMissing(i, a, max, min))
                System.out.println(a[i]);
        }
    }

    public static boolean isMissing(int i, int[] a,int max,int min) {
        for (int j = min; j <= max; i++) {
            if (a[i] == j)
                return false;

        }
        return true;
        }
       
}
