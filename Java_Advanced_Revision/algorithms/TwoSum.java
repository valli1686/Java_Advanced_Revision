package algorithms;
import java.util.*;
public class TwoSum {
    static int[] solve(int[] a, int target) {
        Map<Integer,Integer> seen = new HashMap<>();
        for(int i=0;i<a.length;i++) {
            long need=(long)target-a[i];
            if(need>=Integer.MIN_VALUE && need<=Integer.MAX_VALUE && seen.containsKey((int)need))
                return new int[]{seen.get((int)need),i};
            seen.put(a[i],i);
        }
        return new int[0];
    }
    public static void main(String[] args) { System.out.println(Arrays.toString(solve(new int[]{2,7,11,15},9))); }
}
