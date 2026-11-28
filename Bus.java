package Bus;

//package Bus;

//import DBConnection.DBConnection;
import DBConnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

import  DBConnection.DBConnection;

public class Bus {

    //================ Variables ================//

    private int busId;
    private String busName;
    private String busNumber;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private double price;


    //================ Constructor ================//

    public Bus() {

    }


    public Bus(String busName, String busNumber,
               String source, String destination,
               String departureTime, String arrivalTime,
               double price) {

        this.busName = busName;
        this.busNumber = busNumber;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }


    //================ Getters Setters ================//

    public int getBusId() {
        return busId;
    }

    public void setBusId(int busId) {

        this.busId = busId;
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


    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {

        this.departureTime = departureTime;
    }


    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {

        this.arrivalTime = arrivalTime;
    }


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }



    //================ Add Bus =================//

    public boolean addBus() {

        String query =
                "INSERT INTO bus_master(bus_name,bus_number,source,destination,departure_time,arrival_time,price) VALUES(?,?,?,?,?,?,?)";

        try(Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, busName);
            ps.setString(2, busNumber);
            ps.setString(3, source);
            ps.setString(4, destination);
            ps.setString(5, departureTime);
            ps.setString(6, arrivalTime);
            ps.setDouble(7, price);

            int result = ps.executeUpdate();

            if (result > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    busId = rs.getInt(1);
                }

                createSeats(busId);

                return true;
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return false;
    }

    //================ Create 40 Seats =================//

    private void createSeats(int busId) {


        String query =
                "insert into seat_master(bus_id,seat_no,status) values(?,?,?)";


        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {


            for(int i=1;i<=40;i++) {

                ps.setInt(1,busId);
                ps.setInt(2,i);
                ps.setString(3,"Available");

                ps.addBatch();
            }


            ps.executeBatch();


        } catch(Exception e) {

            System.out.println(e.getMessage());

        }

    }




    //================ Search Bus =================//

    public ArrayList<Bus> searchBus(String source,
                                    String destination) {


        ArrayList<Bus> list = new ArrayList<>();


        Connection con = DBConnection.getConnection();
        String query =
                "select * from bus_master where source=? and destination=?";

          try {
            PreparedStatement ps = con.prepareStatement(query);


            ps.setString(1,source);
            ps.setString(2,destination);


            ResultSet rs = ps.executeQuery();


            while(rs.next()) {


                Bus b = new Bus();


                b.setBusId(rs.getInt("bus_id"));
                b.setBusName(rs.getString("bus_name"));
                b.setBusNumber(rs.getString("bus_number"));
                b.setSource(rs.getString("source"));
                b.setDestination(rs.getString("destination"));
                b.setDepartureTime(rs.getString("departure_time"));
                b.setArrivalTime(rs.getString("arrival_time"));
                b.setPrice(rs.getDouble("price"));


                list.add(b);

            }


        } catch(Exception e) {

            System.out.println(e.getMessage());

        }


        return list;
    }



    //================ Display Bus =================//

    public void displayBus() {


        System.out.println("--------------------------------");
        System.out.println("Bus ID : "+busId);
        System.out.println("Bus Name : "+busName);
        System.out.println("Bus Number : "+busNumber);
        System.out.println("Route : "+source+" to "+destination);
        System.out.println("Departure : "+departureTime);
        System.out.println("Arrival : "+arrivalTime);
        System.out.println("Price : "+price);
        System.out.println("--------------------------------");

    }



    //================ Delete Bus =================//

    public boolean deleteBus(int id) {


        String query =
                "delete from bus_master where bus_id=?";


        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {


            ps.setInt(1,id);


            return ps.executeUpdate()>0;


        } catch(Exception e) {

            System.out.println(e.getMessage());

        }


        return false;
    }


}
