package Bus;

import Bus.Booking;

import DBConnection.DBConnection;
import Validation.Validation;

import java.io.*;
import java.sql.*;
import java.util.Scanner;

public class Ticket {

    //================ Variables =================//

    private int bookingId;
    private String passengerName;
    private String busName;
    private String busNumber;
    private String source;
    private String destination;
    private String journeyDate;
    private String departureTime;
    private int seatNo;
    private double amount;
    private String status;


    //================ Constructor =================//

    public Ticket() {

    }


    public Ticket(int bookingId,
                  String passengerName,
                  String busName,
                  String busNumber,
                  String source,
                  String destination,
                  String journeyDate,
                  String departureTime,
                  int seatNo,
                  double amount,
                  String status) {


        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.busName = busName;
        this.busNumber = busNumber;
        this.source = source;
        this.destination = destination;
        this.journeyDate = journeyDate;
        this.departureTime = departureTime;
        this.seatNo = seatNo;
        this.amount = amount;
        this.status = status;

    }


    //================ Getter Setter =================//

    public int getBookingId() {
        return bookingId;
    }


    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }


    public String getPassengerName() {
        return passengerName;
    }


    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }


    public String getBusName() {
        return busName;
    }


    public void setBusName(String busName) {
        this.busName = busName;
    }


    public String getBusNumber() {
        return busNumber;
    }


    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }


    public String getSource() {
        return source;
    }


    public void setSource(String source) {
        this.source = source;
    }


    public String getDestination() {
        return destination;
    }


    public void setDestination(String destination) {
        this.destination = destination;
    }


    public String getJourneyDate() {
        return journeyDate;
    }


    public void setJourneyDate(String journeyDate) {
        this.journeyDate = journeyDate;
    }


    public String getDepartureTime() {
        return departureTime;
    }


    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }


    public int getSeatNo() {
        return seatNo;
    }


    public void setSeatNo(int seatNo) {
        this.seatNo = seatNo;
    }


    public double getAmount() {
        return amount;
    }


    public void setAmount(double amount) {
        this.amount = amount;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }


    //================ Generate Ticket =================//

    public Ticket generateTicket(int bookingId) {


        Ticket ticket = null;


        String query =
                """
                        select 
                        b.booking_id,
                        u.name,
                        bus.bus_name,
                        bus.bus_number,
                        bus.source,
                        bus.destination,
                        b.journey_date,
                        bus.departure_time,
                        bs.seat_no,
                        b.total_amount,
                        b.status
                        
                        from booking_master b
                        
                        join user_master u
                        on b.user_id=u.user_id
                        
                        join bus_master bus
                        on b.bus_id=bus.bus_id
                        
                        join booking_seat bs
                        on b.booking_id=bs.booking_id
                        
                        where b.booking_id=?
                        """;


        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {


            ps.setInt(1, bookingId);


            ResultSet rs = ps.executeQuery();


            if (rs.next()) {
                ticket = new Ticket();


                ticket.bookingId =
                        rs.getInt("booking_id");


                ticket.passengerName =
                        rs.getString("name");


                ticket.busName =
                        rs.getString("bus_name");


                ticket.busNumber =
                        rs.getString("bus_number");


                ticket.source =
                        rs.getString("source");


                ticket.destination =
                        rs.getString("destination");


                ticket.journeyDate =
                        rs.getString("journey_date");


                ticket.departureTime =
                        rs.getString("departure_time");


                ticket.seatNo =
                        rs.getInt("seat_no");


                ticket.amount =
                        rs.getDouble("total_amount");


                ticket.status =
                        rs.getString("status");
            }


        } catch (Exception e) {

            System.out.println(e.getMessage());

        }


        return ticket;

    }


    //================ Print Ticket =================//
    public void printTicketz() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n");
        System.out.println("================================");
        System.out.println("          BUS TICKET             ");
        System.out.println("================================");


        System.out.println("Booking ID    : " + bookingId);
        System.out.println("Passenger     : " + passengerName);

        System.out.println("--------------------------------");

        System.out.println("Bus Name      : " + busName);
        System.out.println("Bus Number    : " + busNumber);

        System.out.println("Route         : "
                + source + " To " + destination);

        System.out.println("Journey Date  : " + journeyDate);

        System.out.println("Departure     : " + departureTime);

        System.out.println("Seat Number   : " + seatNo);

        System.out.println("Amount        : ₹" + amount);

        System.out.println("Status        : " + status);


        System.out.println("================================");
    }

        public void printTicket() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n");
        System.out.println("================================");
        System.out.println("          BUS TICKET             ");
        System.out.println("================================");


        System.out.println("Booking ID    : "+bookingId);
        System.out.println("Passenger     : "+passengerName);

        System.out.println("--------------------------------");

        System.out.println("Bus Name      : "+busName);
        System.out.println("Bus Number    : "+busNumber);

        System.out.println("Route         : "
                +source+" To "+destination);

        System.out.println("Journey Date  : "+journeyDate);

        System.out.println("Departure     : "+departureTime);

        System.out.println("Seat Number   : "+seatNo);

        System.out.println("Amount        : ₹"+amount);

        System.out.println("Status        : "+status);


        System.out.println("================================");

        System.out.println("     Thank You For Booking      ");

        System.out.println("================================");

        System.out.println("Would you like to download the TXT file?\n" +
                "1. Yes\n" +
                "2. No\n" +
                "\n" );
         int s = Validation.choice("Enter your choice : ");
          if (s>2)
          {
              System.out.println("please enter a valid choice(1 or 2)");
              return;
          }
        if (s==1) {

            try {

                File folder = new File("D:\\Ticket");
                if (!folder.exists()) {
                    folder.mkdirs();
                }

                BufferedWriter bf = new BufferedWriter(
                        new FileWriter("D:\\Ticket\\Ticket_" + bookingId + ".txt"));
                bf.write("Booking ID    : " + bookingId);
                bf.newLine();
                bf.write("Passenger     : " + passengerName);
                bf.newLine();
                bf.write("--------------------------------");
                bf.newLine();
                bf.write("Bus Name      : " + busName);
                bf.newLine();
                bf.write("Bus Number    : " + busNumber);
                bf.newLine();
                bf.write("Route         : " + source + " To " + destination);
                bf.newLine();
                bf.write("Journey Date  : " + journeyDate);
                bf.newLine();
                bf.write("Departure     : " + departureTime);
                bf.newLine();
                bf.write("Seat Number   : " + seatNo);
                bf.newLine();
                bf.write("Amount        : ₹" + amount);
                bf.newLine();
                bf.write("Status        : " + status);
                bf.newLine();

                bf.flush();
                bf.close();
                System.out.println("Payment Successful...");
                System.out.println("================================");
                System.out.println("Ticket Generated Successfully!");
                System.out.println("Location : " + folder.getPath());
                System.out.println("================================");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }
        else
        {
            System.out.println(" Thank You For Booking ");
            return;
        }

    }

    public File printTicketHistory() {
        File folder =null;
        try {

             folder = new File("D:\\BookingtHistory");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            BufferedWriter bf = new BufferedWriter(
                    new FileWriter("D:\\BookingtHistory\\Ticket_" + bookingId + ".txt"
                    ));
            bf.write("Booking ID    : " + bookingId);
            bf.newLine();
            bf.write("Passenger     : " + passengerName);
            bf.newLine();
            bf.write("--------------------------------");
            bf.newLine();
            bf.write("Bus Name      : " + busName);
            bf.newLine();
            bf.write("Bus Number    : " + busNumber);
            bf.newLine();
            bf.write("Route         : " + source + " To " + destination);
            bf.newLine();
            bf.write("Journey Date  : " + journeyDate);
            bf.newLine();
            bf.write("Departure     : " + departureTime);
            bf.newLine();
            bf.write("Seat Number   : " + seatNo);
            bf.newLine();
            bf.write("Amount        : ₹" + amount);
            bf.newLine();
            bf.write("Status        : " + status);
            bf.newLine();

            bf.flush();
            bf.close();

        } catch (Exception e) {
           //System.out.println(e.getMessage());
        }
        return folder;

    }

    public File printBookedTicket() {
        File folder =null;
        try {

            folder = new File("D:\\BookedTicket");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            BufferedWriter bf = new BufferedWriter(
                    new FileWriter("D:\\BookedTicket\\Ticket_" + bookingId + ".txt"
                    ));
            bf.write("Booking ID    : " + bookingId);
            bf.newLine();
            bf.write("Passenger     : " + passengerName);
            bf.newLine();
            bf.write("--------------------------------");
            bf.newLine();
            bf.write("Bus Name      : " + busName);
            bf.newLine();
            bf.write("Bus Number    : " + busNumber);
            bf.newLine();
            bf.write("Route         : " + source + " To " + destination);
            bf.newLine();
            bf.write("Journey Date  : " + journeyDate);
            bf.newLine();
            bf.write("Departure     : " + departureTime);
            bf.newLine();
            bf.write("Seat Number   : " + seatNo);
            bf.newLine();
            bf.write("Amount        : ₹" + amount);
            bf.newLine();
            bf.write("Status        : " + status);
            bf.newLine();

            bf.flush();
            bf.close();

        } catch (Exception e) {
            //System.out.println(e.getMessage());
        }
        return folder;

    }





}