package Bus;

import Bus.Booking;

public class BusLinkedList {

    // First Node
    private BusNode head;


    // Constructor

    public BusLinkedList() {

        head = null;

    }



    //================ Add Bus =================//

    public void addBus(Bus bus) {


        BusNode newNode = new BusNode(bus);


        // If List Empty

        if(head == null) {

            head = newNode;
            return;

        }



        // Move to Last Node

        BusNode temp = head;


        while(temp.getNext() != null) {

            temp = temp.getNext();

        }


        temp.next =newNode;

    }




    //================ Display All Bus =================//

    public void displayBus() {


        if(head == null) {

            System.out.println("No Bus Available");
            return;

        }


        BusNode temp = head;


        while(temp != null) {


            temp.getBus().displayBus();


            temp = temp.getNext();

        }

    }





    //================ Search Bus By ID =================//

    public Bus searchBus(int busId) {


        BusNode temp = head;


        while(temp != null) {


            if(temp.getBus().getBusId() == busId) {

                return temp.getBus();

            }


            temp = temp.getNext();

        }


        return null;

    }





    //================ Remove All Bus =================//

    public void clear() {


        head = null;


    }




    //================ Check Empty =================//

    public boolean isEmpty() {


        return head == null;


    }


}
