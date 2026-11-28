package Validation;

//package User;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Validation {

    static Scanner sc = new Scanner(System.in);

    //================ Name Validation ================//

    public static String getName(String message) {

        while (true) {

            System.out.print(message);
            String name = sc.nextLine().trim();
            if (name.length() < 3) {
                System.out.println(" Name must contain at least 3 letters.");
                continue;
            }
            if (name.matches("[A-Za-z ]{3,40}")) {
                return name;
            }

            System.out.println("Invalid Name. Enter Only Alphabets.");
        }
    }

    //================ Mobile Validation ================//

    public static String getMobile(String message) {

        while (true) {

            System.out.print(message);
            String mobile = sc.nextLine().trim();
            if (mobile.matches("[6-9][0-9]{9}")) {
                return mobile;
            }

            System.out.println("Invalid Mobile Number.");
        }
    }

    //================ Email Validation ================//

    public static String getEmail(String message) {

        while (true) {

            System.out.print(message);
            String email = sc.nextLine().trim();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Invalid Email.");
        }
    }

    //================ Password Validation ================//

    public static String getPassword(String message) {

        while (true) {

            System.out.print(message);
            String pass = sc.nextLine();
            if (pass.contains("-")) {
                System.out.println("Negative value are not allowed.");
                continue;
            }
            if (pass.length() >= 6) {
                return pass;
            }

            System.out.println("Password Must Be At Least 6 Characters.");
        }
    }


    //================ Date Validation ================//

    public static String getJourneyDate(String message) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (true) {

            try {

                System.out.print(message);

                String date = sc.nextLine().trim();

                LocalDate journeyDate = LocalDate.parse(date, formatter);

                if (!journeyDate.isBefore(LocalDate.now())) {
                    return date;
                }

                System.out.println("Journey Date Cannot Be Past.");

            } catch (DateTimeParseException e) {

                System.out.println("Enter Date In YYYY-MM-DD Format.");

            }

        }
    }
    //================ Bus Name Validation ================//

    public static String getBusName(String message) {

        while (true) {

            System.out.print(message);

            String busName = sc.nextLine().trim();

            // Sirf alphabets aur space allow
            if (!busName.matches("[A-Za-z ]+")) {
                System.out.println("Invalid Bus Name! Only alphabets are allowed.");
                continue;
            }

            // Minimum 3 letters hone chahiye
            if (busName.replace(" ", "").length() < 3) {
                System.out.println("Bus Name must contain at least 3 letters.");
                continue;
            }

            return busName;
        }
    }
    public static String getBusNumber(String message) {
        String busId;
        while (true) {

            System.out.print(message);
            busId = sc.nextLine().trim();
            if (busId.contains("-")) {
                System.out.println("Negative value are not allowed.");
                continue;
            }
            break;
        }
        return busId;

    }
    public static String getSource(String message) {

        while (true) {

            System.out.print(message);
            String source = sc.nextLine().trim();

            // Empty input check
            if (source.isEmpty()) {
                System.out.println("Source cannot be empty.");
                continue;
            }

            // Sirf alphabets aur spaces allow
            if (!source.matches("[A-Za-z ]+")) {
                System.out.println("Invalid Source! Only alphabets are allowed.");
                continue;
            }

            return source;
        }
    }
    public static String getDestination(String message) {

        while (true) {

            System.out.print(message);
            String source = sc.nextLine().trim();

            // Empty input check
            if (source.isEmpty()) {
                System.out.println("Destination cannot be empty.");
                continue;
            }

            // Sirf alphabets aur spaces allow
            if (!source.matches("[A-Za-z ]+")) {
                System.out.println("Invalid Destination! Only alphabets are allowed.");
                continue;
            }

            return source;
        }
    }
    public static String getTime(String message) {

        while (true) {

            System.out.print(message);
            String time = sc.nextLine().trim();
            if (time.startsWith("-"))
            {
                System.out.println("Negative value are not allowed.");
                continue;
            }

            // HH:mm format (00:00 to 23:59)
            if (time.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
                return time;
            }

            System.out.println("Invalid Time! Enter time in HH:mm format (e.g. 09:30 or 18:45).");
        }
    }
    public static int getTicketPrice(String message) {

        while (true) {

            System.out.print(message);
            String price = sc.nextLine().trim();
            if (price.startsWith("-"))
            {
                System.out.println("Negative value are not allowed.");
                continue;
            }

            // Sirf numbers allow
            if (!price.matches("\\d+")) {
                System.out.println("Invalid Ticket Price! Only numbers are allowed.");
                continue;
            }

            return Integer.parseInt(price);
        }
    }
    public static int getBusId(String message) {

        while (true) {

            System.out.print(message);
            String busId = sc.nextLine().trim();
            if (busId.startsWith("-"))
            {
                System.out.println("Negative value are not allowed.");
                continue;
            }

            // Sirf numbers allow
            if (!busId.matches("\\d+")) {
                System.out.println("Invalid Bus ID! Only numbers are allowed.");
                continue;
            }

            return Integer.parseInt(busId);
        }
    }
    public static int getSeatNumber(String message) {

        while (true) {

            System.out.print(message);
            String busId = sc.nextLine().trim();
            if (busId.startsWith("-"))
            {
                System.out.println("Negative value are not allowed.");
                continue;
            }

            // Sirf numbers allow
            if (!busId.matches("\\d+")) {
                System.out.println("Invalid Seat Number! Only numbers are allowed.");
                continue;
            }

            return Integer.parseInt(busId);
        }
    }
    public static int choice(String message) {

        while (true) {

            System.out.print(message);
            String busId = sc.nextLine().trim();
            if (busId.startsWith("-"))
            {
                System.out.println("Negative value are not allowed.");
                continue;
            }

            // Sirf numbers allow
            if (!busId.matches("\\d+")) {
                System.out.println("Invalid  choice ! Only numbers are allowed.");
                continue;
            }

            return Integer.parseInt(busId);
        }
    }
}
