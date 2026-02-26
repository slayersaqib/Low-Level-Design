package ParkingLot;

import ParkingLot.Model.Floor;
import ParkingLot.Model.Spots;
import ParkingLot.Model.Vechile;
import ParkingLot.Strategy.FillingStrategy;

import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;

public class FloorManager {
    private List<Floor> listFloor;
    private FillingStrategy fillingStrategy;

    public FloorManager(List<Floor> listFloor, FillingStrategy fillingStrategy) {
        this.listFloor = listFloor;
        this.fillingStrategy = fillingStrategy;
    }

    public void addFloor(Floor floor){
        listFloor.add(floor);
    }

    public int minOperations(int[] nums) {
        Set<Integer> pq = new TreeSet<>();
        for(int i=0;i<nums.length;i++) pq.add(nums[i]);
        int ans=0;

        Iterator<Integer> value = pq.iterator();

        while(value.hasNext()){
            int val = value.next();
            if(val ==0) continue;
            boolean found = false;
            for(int i=0;i<nums.length;i++){
                if(nums[i]<val) {
                    if(found) {
                        ans++;
                        found = false;
                    }
                }
                if(nums[i]== val) found=true;
            }
            if(found==true) ans++;
        }
        return ans;
    }



    public Spots getspace(Vechile vechicle){
        return fillingStrategy.getSpace(vechicle, listFloor);
    }
}
