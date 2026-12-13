package algorithms;
import java.util.*;
public class MonotonicStack {
    static int[] nextGreater(int[] a) {
        int[] result=new int[a.length]; Arrays.fill(result,-1);
        Deque<Integer> stack=new ArrayDeque<>();
        for(int i=0;i<a.length;i++) { while(!stack.isEmpty() && a[stack.peek()]<a[i]) result[stack.pop()]=a[i]; stack.push(i); }
        return result;
    }
    public static void main(String[] args) { System.out.println(Arrays.toString(nextGreater(new int[]{4,2,7,3}))); }
}
