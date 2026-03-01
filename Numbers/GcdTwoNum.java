class GcdTwoNum{

    public static void main(String[] args) {
        int n1 = 10;
        int n2 = 20;
        int temp = 0;
        if (n1 > n2) {
            for (int i = 1; i <= n1 / 2; i++) {
                if (n1 % i == 0 && n2 % i == 0) {
                    if(i>temp)
                    temp = temp + i;
                }
            }
        } else {
            for (int i = 1; i <= n2 / 2; i++) {
                if (n1 % i == 0 && n2 % i == 0) {
                    if (i > temp)
                        temp =  i;
                }
            }
        }
        System.out.println(temp);
    }
}