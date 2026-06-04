package com.prowings;

public class PalindromeNumber {

    public static void main(String[] args) {

        int x = 121;

        if (isPalindrome(x)) {
            System.out.println(x + " is a Palindrome");
        } else {
            System.out.println(x + " is not a Palindrome");
        }
    }

    public static boolean isPalindrome(int x) {

        // Negative numbers are not palindromes
        if (x < 0) {
            return false;
        }

        int original = x;
        int reverse = 0;

        while (x != 0) {
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x = x / 10;
        }

        return original == reverse;
    }
}
