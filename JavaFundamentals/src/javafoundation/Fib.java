package javafoundation;

public class Fib {
    public static void main(String[] args) {
        System.out.println(fib(7));
        System.out.println(fib(9));
    }
    static int fib(int n){
        int first = 0;
        int second = 1;
        int count = 2;
        while(count<=n){
            int temp = second;
            second += first;
            first=temp;
            count++;
        }
        return second;
    }
}
