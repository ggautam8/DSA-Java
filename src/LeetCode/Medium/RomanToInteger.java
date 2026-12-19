import java.util.HashMap;
import java.util.Map;

class Solution13{
    public int romanToInt(String s){
        Map<Character, Integer> mp = new HashMap<>();

        mp.put('I', 1);
        mp.put('V', 5);
        mp.put('X', 10);
        mp.put('L', 50);
        mp.put('C', 100);
        mp.put('D', 500);
        mp.put('M', 1000);

        int res = 0;
        for(int i = 0; i < s.length() - 1; i++){
            if(mp.get(s.charAt(i)) < mp.get(s.charAt(i + 1))){
                res = res - mp.get(s.charAt(i));
            }
            else{
                res = res + mp.get(s.charAt(i));
            }
        }

        return res + mp.get(s.charAt(s.length() - 1));
    }
}
public class RomanToInteger {
    public static void main(String[] args) {
        Solution13 sol = new Solution13();

        String s = "MCMXCIV";
        System.out.print(sol.romanToInt(s));
    }
}
