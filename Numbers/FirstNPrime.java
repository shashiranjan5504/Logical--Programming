

public class FirstNPrime {
    /* public static void main(String[] args) {
        int n = 4;
        
        int count = 0;//1,2  ,3 ,4         //to store the number of prime number 
        int num = 2;//3,4  ,5  ,6  ,7 ,8  ,9            //to start the number 
        while (count< n) {
           
           
            if (isPrime(num)) {
                System.out.println(num);
                count++;
                num++;
            } else 
    
                num++;
            
            
    
        }
    }
    
    public static boolean isPrime(int num) {
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
        
    } */
   


    //sir method
    public static void main(String[] args) {
        int n = 7;
        int count = 0;
        int num = 2;
        while (true) {
            if (isPrime(num)) {
                System.out.println(num);
                count++;
                if(count==n)
                    break;

            }
            num++;

        }
    }

    public static boolean isPrime(int num) {
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                return false;

        }
        return true;
        
    }  
} 

