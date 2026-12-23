package Recursion;

import java.util.Scanner;

class Solution4{
    static final long MOD = 1000000007;

    public int countGoodNumbers(long n) {
        long even = (n + 1) / 2;
        long odd = n / 2;

        long a = power(5, even);
        long b = power(4, odd);

        return (int)((a * b) % MOD);
    }

    public long power(long x, long n) {
        long ans = 1;

        while (n > 0) {
            if (n % 2 == 1) {
                ans = (ans * x) % MOD;
            }

            x = (x * x) % MOD;
            n = n / 2;
        }

        return ans;
    }
}

public class GoodNumbersCont {
    public static void main(String[] args) {
        Solution4 sol = new Solution4();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int n = sc.nextInt();

        int count = sol.countGoodNumbers(5);
        System.out.print("Good numbers of length " + n + " : " + count);

    }
}