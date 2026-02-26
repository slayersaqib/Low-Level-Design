package ParkingLot.Model;

import ParkingLot.Strategy.PaymentStrategy;

import java.util.Date;

public class Ticket {
    private Vechile vechile;
    private Spots spot;
    private Date time;
    private int floorId;
    private PaymentStrategy paymentStrategy;

    public Ticket(Vechile vechile, Spots spot, Date time, PaymentStrategy paymentStrategy, int floorId) {
        this.vechile = vechile;
        this.spot = spot;
        this.time = time;
        this.paymentStrategy = paymentStrategy;
        this.floorId = floorId;
    }

    public Date getTime() {
        return time;
    }

    public int calculateFee(){
        return 0;
    }
}
