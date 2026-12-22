class Solution796{
    public boolean rotateString(String s, String goal){
        if (s.length() != goal.length()) {
            return false;
        }
        String doubledS = s + s;

        return doubledS.contains(goal);
//        for(int i = 0; i < s.length(); i++){
//            String rotated = s.substring(i) + s.substring(0, i);
//
//            if(rotated.equals(goal)){
//                return true;
//            }
//        }    BRUTE FORCE
    }
}
public class RotateString {
    public static void main(String[] args) {
        Solution796 sol = new Solution796();

        String s = "abcde";
        String goal = "cdeba";

        System.out.println(sol.rotateString(s, goal));
    }
}
