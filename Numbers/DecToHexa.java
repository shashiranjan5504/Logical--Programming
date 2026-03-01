public class DecToHexa {
    public static void main(String[] args) {
        int dec = 31;
        System.out.println("Hexa form of "+dec+" is "+decToHexa(dec));
    }

    public static String decToHexa(int dec) {
        String Hexa = "";
        while (dec > 0) {
            if (dec % 16 > 9) {
                Hexa=(char)(dec%16+55)+Hexa;
            }
            else
            Hexa = dec % 16+ Hexa;//yha par  pahle rem+Hexa to add the number from reverse instead of Hexa=Hexa+dec%8
            dec /= 16;
        }
        return Hexa;

    }
}

