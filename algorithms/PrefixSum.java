package algorithms;
import java.util.*;
public class PrefixSum {
    static long count(int[] a,int k) {
        Map<Long,Integer> freq=new HashMap<>(); freq.put(0L,1);
        long sum=0, result=0;
        for(int x:a) { sum+=x; result+=freq.getOrDefault(sum-k,0); freq.merge(sum,1,Integer::sum); }
        return result;
    }
    public static void main(String[] args) { System.out.println(count(new int[]{1,2,3,-2},3)); }
}
