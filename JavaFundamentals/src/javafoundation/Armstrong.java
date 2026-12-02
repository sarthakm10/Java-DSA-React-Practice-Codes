package javafoundation;

public class Armstrong {
    public static void main(String[] args) {
        System.out.println(isArmstrong(153));
        System.out.println(isArmstrong(9474));
        System.out.println(isArmstrong(123));
    }
    static boolean isArmstrong(int n){
        int digits = String.valueOf(n).length();        
        int org = n;
        int sum = 0;
        while(n>0){
            int rem = n % 10;
            sum += (int)Math.pow(rem, digits);
            n /= 10;
        }
        return sum==org;
    }
}
