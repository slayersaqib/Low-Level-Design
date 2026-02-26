package Notification;

public class observer implements observerInterface {

    @Override
    public void notifi(observable obj){
        int val = obj.getTemp();
        System.out.println(val);
    }
}
