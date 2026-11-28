package Bus;

import Bus.Booking;

import DBConnection.DBConnection;
import Bus.Booking;
import java.sql.*;
import java.util.ArrayList;

   class Seat {

    //================ Variables =================//

    private int seatId;
    private int busId;
    private int seatNo;
    private String status;


    //================ Constructor =================//

    public Seat() {

    }


    public Seat(int busId, int seatNo, String status) {

        this.busId = busId;
        this.seatNo = seatNo;
        this.status = status;

    }



    //================ Getter Setter =================//

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }


    public int getBusId() {
        return busId;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }


    public int getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(int seatNo) {
        this.seatNo = seatNo;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }



    //================ Get All Seats =================//

       public ArrayList<Seat> getSeats(int busId) {


           ArrayList<Seat> seats = new ArrayList<>();


           String query =
                   "select * from seat_master where bus_id=? order by seat_no";


           try(Connection con = DBConnection.getConnection();
               PreparedStatement ps = con.prepareStatement(query)) {


               ps.setInt(1,busId);


               ResultSet rs = ps.executeQuery();



               while(rs.next()) {


                   Seat seat = new Seat();


                   seat.setSeatId(rs.getInt("seat_id"));
                   seat.setBusId(rs.getInt("bus_id"));
                   seat.setSeatNo(rs.getInt("seat_no"));
                   seat.setStatus(rs.getString("status"));


                   seats.add(seat);

               }


           }catch(Exception e){

               System.out.println(e.getMessage());

           }


           return seats;

       }

    //================ Display Seat Layout =================//

       public void displaySeatLayout(int busId) {


           ArrayList<Seat> seats = getSeats(busId);



           System.out.println("\n========== SEAT LAYOUT ==========\n");



           int count = 0;



           for(Seat s : seats) {


               if(s.getStatus().equals("Available")) {

                   System.out.printf("[%02d] ",s.getSeatNo());

               }

               else {

                   System.out.print("[❌] ");

               }



               count++;



               // 4 seats per row

               if(count % 4 == 0) {

                   System.out.println("\n");

               }


           }



           System.out.println("===============================");

       }
       //================ Check Seat Available =================//

    public boolean checkSeat(int busId,int seatNo) {


        String query =
                "select status from seat_master where bus_id=? and seat_no=?";


        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {



            ps.setInt(1,busId);
            ps.setInt(2,seatNo);



            ResultSet rs = ps.executeQuery();



            if(rs.next()) {


                return rs.getString("status")
                        .equals("Available");


            }


        }catch(Exception e){

            System.out.println(e.getMessage());

        }


        return false;

    }





    //================ Book Seat =================//

    public boolean bookSeat(int busId,int seatNo) {


        String query =
                "update seat_master set status='Booked' where bus_id=? and seat_no=?";



        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {



            ps.setInt(1,busId);
            ps.setInt(2,seatNo);



            return ps.executeUpdate()>0;


        }catch(Exception e){

            System.out.println(e.getMessage());

        }



        return false;

    }





    //================ Available Seat Count =================//

    public int availableSeatCount(int busId) {


        String query =
                "select count(*) from seat_master where bus_id=? and status='Available'";


        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {


            ps.setInt(1,busId);


            ResultSet rs = ps.executeQuery();


            if(rs.next()) {

                return rs.getInt(1);

            }


        }catch(Exception e){

            System.out.println(e.getMessage());

        }


        return 0;

    }


}
