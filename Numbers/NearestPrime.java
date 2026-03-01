

public class NearestPrime {
    public static void main(String[] args) {
       int n = 10;
       if(isPrime(n)){
           System.out.println("the nearest prime number is " + n);
            return ;//break statemnt only used in loop and switch statement.so we have to use return statment  and we can  also use else statment    
       }
       int prev = n-1, next = n + 1;//--n or ++n nhi karenge toh pahle decrement  karke phir increment karne koi matlab nhi hai 
       while (true) {
           if (isPrime(prev)) {
               System.out.println("the nearest prime num  is " + prev);
               break;
           } else if (isPrime(next)) {
               System.out.println("the nearest prime is " + next);
               break;
           }
           prev--;
           next++;
       }
    
    }
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
        
    }
}
