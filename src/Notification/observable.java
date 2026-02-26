package Notification;

import java.util.List;

public class observable implements ObservableInterface{

    private int temp;
    List<observerInterface> list;


    @Override
    public void add(observerInterface obj) {
        list.add(obj);
    }

    @Override
    public void remove(observerInterface obj) {
        list.remove(obj);
    }

    @Override
    public void update() {
        for(int i=0;i<list.size();i++){
            observerInterface obj = list.get(i);
            obj.notifi(this);
        }
    }

    @Override
    public void change(int val) {
        if(val != temp) update();
    }

    public int getTemp(){
        return temp;
    }
}
