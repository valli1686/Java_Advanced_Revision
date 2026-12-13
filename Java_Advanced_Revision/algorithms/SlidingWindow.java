package algorithms;
import java.util.*;
public class SlidingWindow {
    static int longestUnique(String s) {
        Map<Character,Integer> last=new HashMap<>(); int left=0,best=0;
        for(int right=0;right<s.length();right++) {
            char c=s.charAt(right); left=Math.max(left,last.getOrDefault(c,-1)+1);
            last.put(c,right); best=Math.max(best,right-left+1);
        }
        return best;
    }
    public static void main(String[] args) { System.out.println(longestUnique("abcabcbb")); }
}
