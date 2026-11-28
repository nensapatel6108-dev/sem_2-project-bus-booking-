package Payment;

import Bus.Booking;

import DBConnection.DBConnection;
import Validation.Validation;

import java.sql.*;
import java.util.Scanner;

public class Payment {

    //================ Variables =================//

    private int paymentId;
    private int bookingId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;


    Scanner sc = new Scanner(System.in);



    //================ Constructor =================//

    public Payment() {

    }


    public Payment(int bookingId, double amount,
                   String paymentMethod, String paymentStatus) {

        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;

    }



    //================ Getter Setter =================//

    public int getPaymentId() {
        return paymentId;
    }


    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }


    public int getBookingId() {
        return bookingId;
    }


    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }


    public double getAmount() {
        return amount;
    }


    public void setAmount(double amount) {
        this.amount = amount;
    }


    public String getPaymentMethod() {
        return paymentMethod;
    }


    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }


    public String getPaymentStatus() {
        return paymentStatus;
    }


    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }




    //================ Make Payment =================//

    public boolean makePayment(double amount) {


        this.amount = amount;


        System.out.println("\n========== PAYMENT ==========");

        System.out.println("Amount : ₹" + amount);


        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println("3. Cash");

        int choice;
       while (true) {
            choice = Validation.choice("Choose Payment Method : ");
           if (choice > 3) {
               System.out.println("Enter valid payment method ");
               continue;
           }
           break;
       }
        System.out.flush();



        switch(choice) {


            case 1:
                paymentMethod = "UPI";
                break;


            case 2:
                paymentMethod = "CARD";
                break;


            case 3:
                paymentMethod = "CASH";
                break;


            default:

                System.out.println("Invalid Payment Method");
                return false;

        }



        // Payment successful

        paymentStatus = "Success";


//        System.out.println("Payment Successful...");

        return true;


    }





    //================ Save Payment =================//

    public boolean savePayment() {


        String query =
                "insert into payment_master" +
                        "(booking_id,amount,payment_method,payment_status)" +
                        " values(?,?,?,?)";



        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query,
                    Statement.RETURN_GENERATED_KEYS)) {



            ps.setInt(1,bookingId);
            ps.setDouble(2,amount);
            ps.setString(3,paymentMethod);
            ps.setString(4,paymentStatus);



            int result = ps.executeUpdate();



            if(result>0) {


                ResultSet rs = ps.getGeneratedKeys();


                if(rs.next()) {

                    paymentId = rs.getInt(1);

                }


                return true;

            }



        }catch(Exception e){

            System.out.println(e.getMessage());

        }


        return false;

    }





    //================ Display Payment =================//

    public void displayPayment() {


        System.out.println("-----------------------------");

        System.out.println("Payment ID : "+paymentId);
        System.out.println("Booking ID : "+bookingId);
        System.out.println("Amount : ₹"+amount);
        System.out.println("Method : "+paymentMethod);
        System.out.println("Status : "+paymentStatus);

        System.out.println("-----------------------------");

    }


}

