
class Solution50 {
    public double myPow(double x, int n) {
        long power = n;

        if (power < 0) {
            power = -power;
        }

        double ans = calculate(x, power);

        if (n < 0) {
            return 1 / ans;
        }

        return ans;
    }

    public double calculate(double x, long n) {
        if (n == 0) {
            return 1.0;
        }

        double half = calculate(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        }

        return half * half * x;
    }
}


public class PowImpl {
    public static void main(String[] args) {
        Solution50 sol = new Solution50();

        int x = 2;
        int n = -2;

        double res = sol.myPow(x, n);

        System.out.print("Pow(" + x + ", " + n + "): " + res);
    }
}
