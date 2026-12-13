package algorithms;
import java.util.*;
public class Backtracking {
    static void subsets(int[] a,int i,List<Integer> path,List<List<Integer>> out) {
        if(i==a.length) { out.add(new ArrayList<>(path)); return; }
        path.add(a[i]); subsets(a,i+1,path,out); path.remove(path.size()-1);
        subsets(a,i+1,path,out);
    }
    public static void main(String[] args) { List<List<Integer>> out=new ArrayList<>(); subsets(new int[]{1,2,3},0,new ArrayList<>(),out); System.out.println(out); }
}
