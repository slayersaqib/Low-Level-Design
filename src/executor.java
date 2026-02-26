import javax.swing.tree.TreeNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class executor {

    public static void main(String[] args) throws Exception{

//        Thread t1 = new Thread();
//
//        t1.start();
//
//        t1.join();
//        System.out.println("hello");
//
//        t1.start();
//
//        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 3, 1000, TimeUnit.SECONDS, new ArrayBlockingQueue<>(5));
//        for(int i = 0;i<10;i++){
//            executor.execute(() -> {
//                try {
//                    Thread.sleep(2000);
//                    System.out.println(Thread.currentThread().getName() + "hello");
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
//            });
//        }
        List<Integer> arr = Arrays.asList(8,2,4,5,3,7,1);

        arr = arr.stream().map(n->n*2).toList();

        System.out.println(arr);

        Stream<Integer> st = Stream.of(8,2,4,5,3,7,1);
//
//            long sum = (arr.size()+1)*(arr.size()+2)/2;
//
//            long val = arr.stream().reduce(0, (a, b) -> a + b);
//            System.out.println(sum-val);

//        String[] st = new String[]{"10","6","9","3","+","-11","*","/","*","17","+","5","+"};
//
//        Optional<List<Integer>> obj1 = Optional.of(arr);

        //System.out.println(evalRPN(st));
//        int sum = ((list.size()+1)*(list.size()+2))/2;
//        List<String> names = Arrays.asList("Aava", "spring", "boot");
//        int b = 10;
//        Integer a = 60;
//        String s = String.valueOf(b);
////
////        int val = list.stream()
////                        .reduce(0, (a,b)->a+b);
//
//
//        System.out.println(s);
    }

    public long solve(int a, int b, List<List<pair>> adj, long[][] dp, long[] vis){
        vis[a] = 0;

        PriorityQueue<pair> q = new PriorityQueue<>((p,r) -> p.val - r.val);
        q.add(new pair(0,a));
        while(q.isEmpty()){
            pair arr = q.poll();
            int cost = arr.val;
            int node = arr.dis;
            if(node ==b) return dp[a][b]=cost;
            List<pair> list = adj.get(a);
            for(int i=0;i< list.size();i++){
                int neigh = list.get(i).val;
                int dis = list.get(i).dis;

                if(vis[neigh]> dis+vis[node]){
                    vis[neigh] = dis + vis[node];
                    q.add(new pair((int)vis[neigh], neigh));
                }
            }
        }

        return vis[b];

    }

    public long minimumCost(String s, String t, char[] o, char[] c, int[] cost) {
        List<List<pair>> adj= new ArrayList<>(26);
        for(int i=0;i<26;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<o.length;i++){
            int a = o[i]-'a';
            int b= c[i]-'a';
            int distance = cost[i];
            //System.out.println(a + " " + b + " " + distance);
            List<pair> list = adj.get(a);
            list.add(new pair(b, distance));
            adj.set(i,list);
        }
        for(int i=0;i<adj.size();i++){
            for(int j=0;j<adj.get(i).size();i++){
                System.out.print(i + " " + adj.get(i).get(j).val + " " + adj.get(i).get(j).dis + " ");
            }
            System.out.println();
        }
        long dp[][] = new long[26][26];
        for(int i=0;i<26;i++){
            Arrays.fill(dp[i], Long.MAX_VALUE);
        }

        long ans = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=t.charAt(i)){
                int a = s.charAt(i)-'a';
                int b = t.charAt(i)-'a';
                System.out.println(a + " " + b);
                if (dp[a][b] != Long.MAX_VALUE) ans += dp[a][b];
                else {
                    long vis[] = new long[26];
                    Arrays.fill(vis, Long.MAX_VALUE);
                    long temp =  solve(a, b, adj, dp,vis);
                    if(temp == Long.MAX_VALUE) return -1;
                    ans += temp;
                }
            }
        }
        return ans;

    }

}

class pair{
    int val;
    int dis;

    pair(int val , int dis){
        this.val = val;
        this.dis = dis;
    }

}
