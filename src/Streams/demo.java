package Streams;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class demo extends Object{
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1,2,3,4,5);

        List<String> str = Arrays.asList("siug", "svnsig", "sfisef", "abc", "bcd", "def");

        double d = 0.1d + 0.2d;
        double e = 0.3d;

        BigDecimal d1 = new BigDecimal(0.1 + 0.2);
        //BigDecimal e1 = new BigDecimal(0.2);
        BigDecimal e2 = new BigDecimal(0.3);

        System.out.println(d1 == e2);


        Optional<String> s = str.stream().skip(1).findFirst();
        System.out.println(s.get());
        Optional<String> st = str.stream().findAny();
        System.out.println(st.get());
        //cdcdcdscheduler.schedule(()-> System.out.println("hello"), 5, TimeUnit.SECONDS);

    }

    public int[] sortByBits(int[] arr) {
        Arrays.sort(arr);
        Map<Integer, List<Integer> > mp = new TreeMap<>();
        int k=0;

        for(int i=0;i<arr.length;i++){
            int cnt = solve(arr[i]);

            List<Integer> temp = mp.getOrDefault(cnt, new ArrayList<>());

            temp.add(arr[i]);
            mp.put(cnt,temp);
        }

        for(Map.Entry<Integer, List<Integer>> e : mp.entrySet()){
            List<Integer> temp = e.getValue();
            for(int j=0;j<temp.size();j++) {
                arr[k] = temp.get(j);
                k++;
            }
        }
        return arr;
    }

    int solve(int val){
        int cnt = 0;
        while(val>0){
            cnt += (val&1);
            val = val>>1;
        }
        return cnt;
    }


}
