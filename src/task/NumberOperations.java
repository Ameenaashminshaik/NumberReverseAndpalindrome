package task;

public class NumberOperations {

    public int reverseNumber(int num) {
        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return reversed;
    }

    public boolean isPalindrome(int num) {
        return num == reverseNumber(num);
    }

    public static void main(String[] args) {
        NumberOperations obj = new NumberOperations();

        int num1 = 1234;
        System.out.println("Reverse of " + num1 + ": " + obj.reverseNumber(num1));

        int num2 = 1221;
        System.out.println("Is " + num2 + " a palindrome? " + obj.isPalindrome(num2));
    }
}