package Admin;
import Bus.Booking;
import Bus.BusLinkedList;
import Bus.Bus;
import java.sql.*;

import DBConnection.DBConnection;
import Validation.Validation;

import java.sql.*;
import java.util.Scanner;


public class Admin {


    Scanner sc = new Scanner(System.in);



    //================ Admin Login =================//

    public boolean adminLogin(String username, String password) {


        Connection con = DBConnection.getConnection();
        // Default Admin Login
        try {

            String query = "select * from admin where name = ? and password = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String adnname = rs.getString("name");
                String adpass = rs.getString("password");


                if (adnname.equals(username) &&
                        adpass.equals(password)) {

                    return true;

                }

            }


        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }



    //================ Add Bus =================//

       public  void addBus() {


        System.out.println("\n========== ADD BUS ==========");



        String name = Validation.getBusName("Enter Bus Name : ");


        String number = Validation.getBusNumber("Enter Bus Number : ");

           String source;
           String destination;

        while (true) {
            source =Validation.getSource("Enter Source : ");
           destination  = Validation.getDestination("Enter Destination : ");

            if (source.equals(destination)) {
                System.out.println("Source and Destination can not be same");
               continue;
            }
            break;
        }


           String departure;
           String arrival;
          while (true) {
               departure =Validation.getTime("Enter Departure Time : ");
               arrival = Validation.getTime("Enter Arrival Time : ");
              if (departure.equals(arrival)) {
                  System.out.println("Departure time and Arrival Time can not be same");
                  continue;
              }
              break;
          }

        double price = Validation.getTicketPrice("Enter Ticket Price : ");




        Bus bus = new Bus(
                name,
                number,
                source,
                destination,
                departure,
                arrival,
                price
        );



        if(bus.addBus()) {

            System.out.println("Bus Added Successfully");

            System.out.println("40 Seats Created Automatically");

        }

        else {

            System.out.println("Bus Add Failed");

        }


    }


    //================ View All Bus =================//

    public void viewAllBus() {


        String query =
                "select * from bus_master";


        try(Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement()) {



            ResultSet rs =
                    st.executeQuery(query);



            System.out.println("\n========== ALL BUS ==========");



            while(rs.next()) {


                System.out.println("-------------------------");

                System.out.println("Bus ID : "
                        +rs.getInt("bus_id"));

                System.out.println("Name : "
                        +rs.getString("bus_name"));

                System.out.println("Number : "
                        +rs.getString("bus_number"));

                System.out.println("Route : "
                        +rs.getString("source")
                        +" To "
                        +rs.getString("destination"));


                System.out.println("Price : "
                        +rs.getDouble("price"));


            }


        }
        catch(Exception e){

            System.out.println(e.getMessage());

        }


    }





    //================ Delete Bus =================//

    public void deleteBus() {

        Bus bus = new Bus();

       while (true) {
           int id = Validation.getBusId("Enter Bus ID : ");
           if (bus.deleteBus(id)) {

               System.out.println("Bus Deleted Successfully");
             break;
           } else {

               System.out.println("Bus ID not found");

           }
       }

    }



    //================ Update Bus Price =================//

    public void updatePrice() {
        Connection con = DBConnection.getConnection();
        int id;
        while (true) {

             id = Validation.getBusId("Enter Bus ID : ");
            String sql ="select * from bus_master where bus_id =?";
            try {
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
              ResultSet r =  pst.executeQuery();
              if (r.next())
              {
                  break;
              }
              else  {
                  System.out.println("Bus ID not found");
              }
            }catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }

        double price=Validation.getTicketPrice("Enter New Ticket Price : ");


        String query =
                "update bus_master set  price=? where bus_id=?";

        try{

            PreparedStatement ps = con.prepareStatement(query) ;



            ps.setDouble(1,price);

            ps.setInt(2,id);



            if(ps.executeUpdate()>0) {


                System.out.println("Price Updated");


            }
            else {


                System.out.println("Update Failed");

            }



        }
        catch(Exception e){

            System.out.println(e.getMessage());

        }


    }


    //================ View Booking =================//
    public void viewBooking() {

        String query =
                """
                select 
                b.booking_id,
                u.name,
                bus.bus_name,
                b.journey_date,
                b.total_amount,
                b.status
    
                from booking_master b
    
                join user_master u
                on b.user_id = u.user_id
    
                join bus_master bus
                on b.bus_id = bus.bus_id
    
                order by b.journey_date asc
                """;

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n====== ALL BOOKINGS ======");

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println("-------------------------");

                System.out.println(
                        "Booking ID : "
                                + rs.getInt("booking_id"));

                System.out.println(
                        "User Name : "
                                + rs.getString("name"));

                System.out.println(
                        "Bus Name : "
                                + rs.getString("bus_name"));

                System.out.println(
                        "Date : "
                                + rs.getDate("journey_date"));

                System.out.println(
                        "Amount : ₹"
                                + rs.getDouble("total_amount"));

                System.out.println(
                        "Status : "
                                + rs.getString("status"));
            }

            if(!found) {
                System.out.println("No bookings found.");
            }

        }
        catch(Exception e) {

            System.out.println(e.getMessage());

        }
    }


}
