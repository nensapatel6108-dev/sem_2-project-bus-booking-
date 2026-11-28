package Bus;

import DBConnection.DBConnection;
//import User.Validation;
 import User.User;
 import Validation.Validation;
 import Payment.Payment;

import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Booking {

    Scanner sc = new Scanner(System.in);


    private int bookingId;
    private User user;



    //================ Constructor =================//

    public Booking(User user) {

        this.user = user;

    }



    //================ Start Booking =================//

    public void startBooking() {


        System.out.println("\n========== BUS SEARCH ==========");

        String source ;

        String destination ;
        while (true) {
            source =Validation.getSource("Enter Source : ");
            System.out.flush();
            destination  = Validation.getDestination("Enter Destination : ");

            if (source.equals(destination)) {
                System.out.println("Source and Destination can not be same");
                continue;
            }
            break;
        }

        String journeyDate =
                Validation.getJourneyDate("Enter Journey Date(yyyy-MM-dd) : ");


        Bus busObject = new Bus();


        ArrayList<Bus> buses =
                busObject.searchBus(source, destination);
               // busObject.searchBus(source, destination, journeyDate);


        if (buses.size() == 0) {

            System.out.println("No Bus Available");

            return;

        }


        //================ Linked List Use =================//

        BusLinkedList list = new BusLinkedList();


        for (Bus b : buses) {

            list.addBus(b);

        }


        System.out.println("\nAvailable Buses");


        list.displayBus();


       int busId ;
        Bus selectedBus;
        while (true) {

        busId = Validation.getBusId("Enter Bus ID : ");


         selectedBus =
                list.searchBus(busId);


        if (selectedBus == null) {

            System.out.println("Invalid Bus");
            continue;

        }
        break;
    }




        //================ Seat Selection =================//

        Seat seat = new Seat();


        seat.displaySeatLayout(busId);
       // seat.displaySeatLayout(busId, journeyDate);

        int seatNo;
       while (true) {

         seatNo = Validation.getSeatNumber("Enter Seat Number : ");

         if (seatNo < 1 || seatNo > 40) {
             System.out.println("Invalid Seat Number");
             System.out.println("please Enter seat number must be between 1 to 40  " );
             continue;
         }


          if (!seat.checkSeat(busId, seatNo)) {


              System.out.println("Seat Already Booked");

              continue;

          }
          break;
      }





        //================ Create Booking =================//

        int id =
                createBooking(user.getUserId(),
                        busId,
                        journeyDate,
                        selectedBus.getPrice());



        if(id>0) {


            bookingId=id;


            seat.bookSeat(busId,seatNo);



            saveBookingSeat(bookingId,seatNo);


            //================ Payment =================//

            Payment payment = new Payment();


            boolean result =
                    payment.makePayment(selectedBus.getPrice());



            if(result) {


                payment.setBookingId(bookingId);

                payment.savePayment();



                //================ Ticket =================//

                Ticket ticket = new Ticket();


                Ticket finalTicket =
                        ticket.generateTicket(bookingId);



                if(finalTicket!=null) {


                    finalTicket.printTicket();

                }


            }


        }

    }
    //================ Insert Booking =================//

    private int createBooking(int userId,
                              int busId,
                              String date,
                              double amount) {



        String query = """
insert into booking_master
(user_id,bus_id,journey_date,booking_date,status,total_amount)
values(?,?,?,?,?,?)
""";

        try(Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1,userId);
            ps.setInt(2,busId);
            ps.setDate(3,Date.valueOf(date));
            ps.setDate(4,new Date(System.currentTimeMillis()));
            ps.setString(5,"BOOKED");
            ps.setDouble(6,amount);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()) {
                return rs.getInt(1);
            }

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }





    //================ Save Seat =================//

    private void saveBookingSeat(int bookingId,
                                 int seatNo) {


        String query =
                """
                insert into booking_seat
                (booking_id,seat_no)

                values(?,?)
                """;



        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query)) {



            ps.setInt(1,bookingId);

            ps.setInt(2,seatNo);


            ps.executeUpdate();



        }catch(Exception e){

            System.out.println(e.getMessage());

        }


    }

    public void viewBookedTickets() {

        Ticket ticket = new Ticket();

        try (Connection con = DBConnection.getConnection()) {

            String query = """
                    SELECT booking_id
                    FROM booking_master
                    WHERE user_id = ?
                    AND status = 'BOOKED'
                    ORDER BY booking_id DESC
                    """;

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, user.getUserId());

            ResultSet rs = ps.executeQuery();

            ArrayList<Integer> bookingIds = new ArrayList<>();

            while (rs.next()) {
                bookingIds.add(rs.getInt("booking_id"));
            }

            if (bookingIds.isEmpty()) {
                System.out.println("No Booked Tickets Found.");
                return;
            }


            System.out.println("\n========== YOUR BOOKED TICKETS ==========\n");
            for (int bookingId : bookingIds) {

                Ticket t = ticket.generateTicket(bookingId);

                if (t != null) {
                    t.printTicketz();
                }
            }

            System.out.println("Would you like to download the TXT file?\n" +
                    "1. Yes\n" +
                    "2. No\n" +
                    "\n");
            int s;
            while (true){
                 s = Validation.choice("Enter your choice : ");
            if (s > 2) {
                System.out.println("please enter a valid choice(1 or 2)");
                continue;

            }
            break;
        }
            File folder = null;


            if (s==1) {

                for (int bookingId : bookingIds) {

                    Ticket t = ticket.generateTicket(bookingId);

                    if (t != null) {
                        folder = t.printBookedTicket();
                    }
                }

                System.out.println("================================");
                System.out.println("Booked Tickets: ");
                System.out.println("Location : " + folder.getPath());
                System.out.println("================================");
            }
            else {
                System.out.println(" Thank for check Booked Tickets.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void cancelTicket() {
        Connection con = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);
        int bookingId;
// System.out.print("Enter Booking ID : ");
        while (true) {
            bookingId = Validation.getBusId("Enter Booking ID : ");
            String sql = "select * from booking_master where booking_id =?";
            try {
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, bookingId);
                ResultSet r = pst.executeQuery();
                if (r.next()) {
                    break;
                } else {
                    System.out.println("Booking ID not found");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        int seatNo;
        while (true) {
            seatNo = Validation.getSeatNumber("Enter Seat No : ");
            if (seatNo < 1 || seatNo > 40) {
                System.out.println("Invalid Seat Number");
                System.out.println("please Enter seat number must be between 1 to 40 ");
                continue;
            }
            break;
        }
        try {
            String query = "SELECT bus_id FROM booking_master WHERE booking_id=? AND user_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookingId);
            ps.setInt(2, user.getUserId());
            ResultSet rs = ps.executeQuery();
            int busId = 0;
            if (rs.next()) {
                busId = rs.getInt("bus_id");
            }
            String q1 =
                    "UPDATE booking_master SET status='Cancelled' WHERE booking_id=? AND user_id=?";
            String q2 =
                    "UPDATE seat_master SET status='Available' WHERE seat_no=? AND bus_id=?";
            PreparedStatement ps1 = con.prepareStatement(q1);
            PreparedStatement ps2 = con.prepareStatement(q2);
// booking cancel
            ps1.setInt(1, bookingId);
            ps1.setInt(2, user.getUserId());
            int r = ps1.executeUpdate();
            if (r == 0) {
                System.out.println("Invalid Booking ID");
                return;
            }
// seat available
            ps2.setInt(1, seatNo);
            ps2.setInt(2, busId);
            int r1 = ps2.executeUpdate();
            if (r1 > 0) {
                System.out.println("Ticket Cancelled Successful");
            } else {
                System.out.println("Invalid Seat NO ");
            }
        }
         catch(Exception e){
                System.out.println(e.getMessage());
            }

    }
      public void BookingHistory() {

        Ticket ticket = new Ticket();

        try (Connection con = DBConnection.getConnection()) {

            String query = """
                SELECT booking_id
                FROM booking_master
                WHERE user_id = ?
                ORDER BY booking_id DESC
                """;

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, user.getUserId());

            ResultSet rs = ps.executeQuery();

            ArrayList<Integer> bookingIds = new ArrayList<>();

            while (rs.next()) {
                bookingIds.add(rs.getInt("booking_id"));
            }

            if (bookingIds.isEmpty()) {
                System.out.println(" Booking History Not Found.");
                return;
            }

            System.out.println("\n========== YOUR BOOKING HISTORY ==========\n");
            for (int bookingId : bookingIds) {

                Ticket t = ticket.generateTicket(bookingId);

                if (t != null) {
                    t.printTicketz();
                }
            }
           File folder =null;
            System.out.println("Would you like to download the TXT file?\n" +
                    "1. Yes\n" +
                    "2. No\n" +
                    "\n" );
            int s;
            while (true) {
                 s = Validation.choice("Enter your choice : ");
                if (s > 2) {
                    System.out.println("please enter a valid choice(1 or 2)");
                     continue;
                }
                break;
            }
            if (s==1) {
                for (int bookingId : bookingIds) {

                    Ticket t = ticket.generateTicket(bookingId);


                    if (t != null) {

                        folder = t.printTicketHistory();
                    }

                }
                System.out.println("================================");
                System.out.println("Booking History ");
                System.out.println("Location : " + folder.getPath());
                System.out.println("================================");
            }
            else
            {
                System.out.println(" Thank you for check  Booking History");
            }
        } catch (Exception e) {
            System.out.println("Booking History Empty");
        }

    }



}