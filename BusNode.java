package Bus;

import Bus.Booking;

public class BusNode {

    // Bus Object Store
    Bus bus;

    // Next Node Reference
    BusNode next;


    // Constructor

    public BusNode(Bus bus) {

        this.bus = bus;
        this.next = null;

    }


    // Getter

    public Bus getBus() {

        return bus;

    }


    public BusNode getNext() {

        return next;

    }


    // Setter

//    public void setNext(BusNode next) {
//
//        this.next = next;
//
//    }

}
