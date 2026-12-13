package algorithms;
import java.util.*;
public class TopKElements {
    static List<Integer> largest(int[] a,int k) {
        if(k<1 || k>a.length) throw new IllegalArgumentException("Invalid k");
        PriorityQueue<Integer> heap=new PriorityQueue<>();
        for(int x:a) { heap.offer(x); if(heap.size()>k) heap.poll(); }
        List<Integer> result=new ArrayList<>(heap); result.sort(Comparator.reverseOrder()); return result;
    }
    public static void main(String[] args) { System.out.println(largest(new int[]{8,2,9,1,5},3)); }
}
