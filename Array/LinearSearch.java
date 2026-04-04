public class LinearSearch {
    public static void main(String[] args) {
        int a[] = { 10, 20, 30, 40, 50, 31 };
        int target = 31;
        for (int i = 0; i < a.length; i++) {
            if (target == a[i]) {
                System.out.println("the target  element is present at index " + i);
                return;
            }
        }
        System.out.println("element not found");
        
    }
}
