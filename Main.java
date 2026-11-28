package Main;
//package Main;

import DBConnection.DBConnection;
import User.User;
//import User.Validation;
//import Bus.Admin;
import Admin.Admin;
import Validation.Validation;
import User.User;
import Bus.Booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Main {


    static Scanner sc = new Scanner(System.in);



    public static void main(String[] args) throws SQLException {


        while(true) {


            System.out.println("\n=================================");
            System.out.println(" BUS TICKET BOOKING SYSTEM ");
            System.out.println("=================================");


            System.out.println("1. Admin Login");
            System.out.println("2. User Register");
            System.out.println("3. User Login");
            System.out.println("4. Exit");


            int choice = Validation.choice("Enter choice : ");



            switch(choice) {


                case 1:

                    adminLogin();

                    break;



                case 2:

                    register();

                    break;



                case 3:

                    login();

                    break;



                case 4:

                    System.out.println("Thank You For Using System");

                    System.exit(0);


                default:

                    System.out.println("Invalid Choice");


            }


        }


    }





    //================ Admin Login =================//

    public static void adminLogin() {


        System.out.println("\n========== ADMIN LOGIN ==========");



        String username = Validation.getName("Enter Username : ");


        String password = Validation.getPassword("Enter Password : ");



        Admin admin = new Admin();



        if(admin.adminLogin(username,password)) {


            System.out.println("Admin Login Successful");


            adminMenu(admin);


        }

        else {


            System.out.println("Invalid Admin Details");


        }


    }

    //================ Admin Menu =================//

    public static void adminMenu(Admin admin) {


        while(true) {


            System.out.println("\n========== ADMIN MENU ==========");


            System.out.println("1. Add Bus");

            System.out.println("2. View All Bus");

            System.out.println("3. Delete Bus");

            System.out.println("4. Update Bus Price");

            System.out.println("5. View All Booking");

            System.out.println("6. Logout");



            int ch = Validation.choice("Enter choice : ");



            switch(ch) {


                case 1:

                    admin.addBus();

                    break;



                case 2:

                    admin.viewAllBus();

                    break;



                case 3:

                    admin.deleteBus();

                    break;



                case 4:

                    admin.updatePrice();

                    break;



                case 5:

                    admin.viewBooking();

                    break;



                case 6:

                    return;



                default:

                    System.out.println("Invalid Choice");

            }


        }


    }






    //================ User Register =================//

    public static void register() throws SQLException {


        System.out.println("\n========== REGISTER ==========");



        String name =
                Validation.getName("Enter Name : ");



        String mobile =
                Validation.getMobile("Enter Mobile Number  : ");


        String email =
                Validation.getEmail("Enter Email : ");


        String password = Validation.getPassword("Enter Password : ");




        User user =
                new User(name,mobile,email,password);




        if(user.registerUser()) {


            System.out.println("Registration Successful");

            System.out.println("User ID : "
                    +user.getUserId());


        }

        else {


            System.out.println("Registration Failed");


        }


    }






    //================ User Login =================//

    public static void login() {


        System.out.println("\n========== USER LOGIN ==========");



        String email =
                    Validation.getEmail("Enter Email : ");



        String password =
                Validation.getPassword("Enter Password : ");




        User user =
                User.loginUser(email,password);



        if(user!=null) {


            System.out.println("Login Successful");

            System.out.println("Welcome "
                    +user.getName());



            userMenu(user);


        }

        else {


            System.out.println("Invalid Email Or Password");


        }


    }






    //================ User Menu =================//

    public static void userMenu(User user) {

        Booking booking = new Booking(user);

        while(true) {


            System.out.println("\n========== USER MENU ==========");


            System.out.println("1. Book Ticket");

            System.out.println("2. View Profile");

            System.out.println("3. View Booked Ticket");

            System.out.println("4. Cancel Ticket ");

            System.out.println("5. Booking History ");

            System.out.println("6. Logout");




            int ch=Validation.choice("Enter choice : ");




            switch(ch) {


                case 1:

                    booking.startBooking();


                    break;



                case 2:


                    user.displayUser();


                    break;


                case 3:
                    booking.viewBookedTickets();
                    break;

                case 4:
                    booking.cancelTicket();
                    break;

                case 5:
                    booking.BookingHistory();
                    break;

                case 6:
                    return;

                default:


                    System.out.println("Invalid Choice");


            }


        }


    }



}
