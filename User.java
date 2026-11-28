package User;
//import ;
import DBConnection.DBConnection;
import Bus.Booking;
import java.sql.*;
import java.util.HashMap;


//import static DBConnection.DBConnection.getConnection;

public class User {

    //================ Variables =================//

    private int userId;
    private String name;
    private String mobile;
    private String email;
    private String password;


    // HashMap for login cache

    private static HashMap<String, User> userMap = new HashMap<>();



    //================ Constructor =================//

    public User() {

    }


    public User(String name, String mobile, String email, String password) {

        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.password = password;

    }



    //================ Getter Setter =================//

    public int getUserId() {
        return userId;
    }


    public void setUserId(int userId) {
        this.userId = userId;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getMobile() {
        return mobile;
    }


    public void setMobile(String mobile) {
        this.mobile = mobile;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }




    //================ Register User =================//

    public boolean registerUser() throws SQLException {

        Connection con = DBConnection.getConnection();

        String query =
                "INSERT INTO user_master(name,mobile,email,password) VALUES(?,?,?,?)";

        PreparedStatement ps =
                con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1,name);
        ps.setString(2,mobile);
        ps.setString(3,email);
        ps.setString(4,password);

        int result = ps.executeUpdate();

        if(result > 0){

            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()){

                userId = rs.getInt(1);
            }

            userMap.put(email,this);

            return true;
        }
        return false;
    }





    //================ Login User =================//

    public static User loginUser(String email,String password) {



        String query =
                "select * from user_master where email=? and password=?";



        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {



            ps.setString(1,email);
            ps.setString(2,password);



            ResultSet rs = ps.executeQuery();



            if(rs.next()) {


                User u = new User();


                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));



                userMap.put(email,u);


                return u;

            }



        }catch(Exception e){

            System.out.println(e.getMessage());

        }



        return null;

    }





    //================ Display User =================//

    public void displayUser(){


        System.out.println("-----------------------------");

        System.out.println("User ID : "+userId);
        System.out.println("Name : "+name);
        System.out.println("Mobile : "+mobile);
        System.out.println("Email : "+email);

        System.out.println("-----------------------------");


    }


}