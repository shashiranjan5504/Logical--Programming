public class DecToOctal {
    public static void main(String[] args) {
        int dec = 16;
        System.out.println("octal form of "+dec+" is "+decToOctal(dec));
    }

    public static String decToOctal(int dec) {
        String octal = "";
        while (dec > 0) {
            octal = dec % 8 + octal;//yha par  pahle rem+octal to add the number from reverse instead of octal=octal+dec%8
            dec /= 8;
        }
        return octal;

    }
}
