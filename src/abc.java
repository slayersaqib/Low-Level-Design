import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

public class abc {

    public int countCoveredBuildings(int n, int[][] bd) {
        Map<pair1,Integer> mp = new TreeMap<>((p, q)->{
            if(p.a == q.a) return p.b-q.b;
            return p.a-q.a;
        });
        int[] prerow = new int[n+1];
        int[] precol = new int[n+1];
        int[] postrow = new int[n+1];
        int[] postcol = new int[n+1];
        for(int i=0;i< bd.length;i++){
            int p = bd[i][0];
            int q =bd[i][1];
            mp.put(new pair1(p,q),1);
            postrow[p]++;
            postcol[q]++;
        }
        int ans=0;
        for(Map.Entry<pair1, Integer> it : mp.entrySet()){
            int a = it.getKey().a;
            int b= it.getKey().b;

            postcol[b]--;
            postrow[a]--;
            if(prerow[a]>0 && precol[b]>0 && postrow[a]>0 && postcol[b]>0){
                ans++;
            }
            prerow[a]++;
            precol[b]++;
        }
        return ans;

    }
}

class pair1{
    int a;
     int b;
    pair1(int a, int b){
        this.a=a;
        this.b=b;
    }
}
