public class FindMostRepetitiveEle {
    public static void main(String[] args) {
        int a[] = { 10, 20, 10, 30, 20, 10 };
        boolean b[] = new boolean[a.length];
        int bigOcc = 0;// to compare the occ and find the maximum occ.
        int mostRepEle = 0;//to store the most repetitive element .
        for (int i = 0; i < a.length; i++) {
            int count = 1;
            if (b[i] == false) {
                for (int j = i + 1; j < a.length; j++) {
                    if (a[i] == a[j]) {
                        count++;
                        b[j] = true;
                    }
                }
                if (count > bigOcc) {
                    bigOcc = count;
                    mostRepEle = a[i];
                }
            }

        }
        System.out.println(mostRepEle);
    }
}
