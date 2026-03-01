public class DecTOBin {
    public static void main(String[] args) {
        int dec = 9;
        System.out.println(decToBin(dec));
    }

    public static String decToBin(int dec) {
        String bin = "";
        while (dec > 0) {
            bin = (dec % 2) + bin;
            dec /= 2;
        }
        return bin;
    }
}
