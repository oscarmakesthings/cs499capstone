import java.util.*;
import java.sql.*;

public class NationalParksApp {

    static final String JDBC_URL = "jdbc:mysql://localhost:3306/NationalParks?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASSWORD = "kenobi1111";

    public static void main(String[] args) {

        Scanner scanChoice = new Scanner(System.in);
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/NationalParks?useSSL=false&serverTimezone=UTC",
                    "root",
                    "kenobi1111");

            boolean running = true;

            while (running) {
                System.out.println("Welcome to the National Parks Database.");
                System.out.println("Please enter a number from 1 - 6:");
                System.out.println(" 1. ADD A NEW USER TO THE DATABASE");
                System.out.println(" 2. CHECK FOR ACCOMMODATIONS WITHIN YOUR BUDGET");
                System.out.println(" 3. RECORD NEW VISIT");
                System.out.println(" 4. SHOW WILDLIFE WITHIN A PARK");
                System.out.println(" 5. CHECK ENTRY FEE FOR A GIVEN PARK");
                System.out.println(" 6. EXIT THE DATABASE");

                String userChoice = scanChoice.nextLine();

                switch (userChoice) {
                    case "1":
                        addNewUser(scanChoice, conn);
                        running = false;
                        break;

                    case "2":
                        budgetCheck(scanChoice, conn);
                        running = false;
                        break;

                    case "3":
                        recordNewVisit(scanChoice, conn);
                        running = false;
                        break;

                    case "4":
                        showWildlife(scanChoice, conn);
                        running = false;
                        break;

                    case "5":
                        checkEntryFee(scanChoice, conn);
                        running = false;
                        break;

                    case "6":
                        System.out.println("Thank you. Goodbye.");
                        running = false;
                        break;

                    default:
                        System.out.println("Please enter a valid option.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Connection closed.");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            scanChoice.close();
        }
    }

    public static void addNewUser(Scanner scanChoice, Connection conn) {
        System.out.println("Adding a new user...");

        try {
            System.out.print("Please enter the visitor's full name: ");
            String newUsername = scanChoice.nextLine();

            System.out.print("Please enter the visitor's email: ");
            String newUserEmail = scanChoice.nextLine();

            System.out.print("Enter a single digit userID between 3-10: ");
            int newUserID = scanChoice.nextInt();

            int newUserTotalParks = 0;

            String sqlInsert = "INSERT INTO Visitor (visitorID, visitorName, email, totalParksVisited) VALUES (?, ?, ?, ?)";
            PreparedStatement userStatement = conn.prepareStatement(sqlInsert);

            userStatement.setInt(1, newUserID);
            userStatement.setString(2, newUsername);
            userStatement.setString(3, newUserEmail);
            userStatement.setInt(4, newUserTotalParks);

            int rowsInserted = userStatement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("New visitor added.");
            } else {
                System.out.println("Failed to add the visitor.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void budgetCheck(Scanner scanChoice, Connection conn) {
        System.out.println("Let's check accommodations..");
        System.out.println("What is your maximum budget?");

        int userBudget = scanChoice.nextInt();
        scanChoice.nextLine();
        String sqlThree = " SELECT accommodationsName, price FROM Accommodations WHERE price <= ?";

        try {
            PreparedStatement budgetStatement = conn.prepareStatement(sqlThree);
            budgetStatement.setInt(1, userBudget);

            ResultSet budgetResultSet = budgetStatement.executeQuery();

            System.out.println("Accommodations within your budget: ");
            while (budgetResultSet.next()) {
                String accommodationName = budgetResultSet.getString("accommodationsName");
                double accommodationsPrice = budgetResultSet.getDouble("price");
                System.out.println(accommodationName + " " + " - $" + accommodationsPrice);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void recordNewVisit(Scanner scanChoice, Connection conn) {
        System.out.println("Recording a new visit...");

        try {

            System.out.print("Enter a unique visit ID#: ");
            int visitIdNum = scanChoice.nextInt();
            scanChoice.nextLine();

            System.out.print("Enter Park Name: ");
            String parkName = scanChoice.nextLine();
            scanChoice.nextLine();

            System.out.print("Enter Visit Date (YYYY-MM-DD): ");
            String visitDate = scanChoice.nextLine();

            String insertVisitSQL = "INSERT INTO Visits (visitID, parkName, yearVisited) VALUES (?, ?, ?)";

            PreparedStatement visitStatement = conn.prepareStatement(insertVisitSQL);
            visitStatement.setInt(1, visitIdNum);
            visitStatement.setString(2, parkName);
            visitStatement.setString(3, visitDate);

            int rowsInserted = visitStatement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Visit recorded successfully!");
            } else {
                System.out.println("Visit recording failed.");
            }

        } catch (SQLException e) {
            System.out.println("Error recording the visit:");
            e.printStackTrace();
        }
        ;
    }

    public static void showWildlife(Scanner scanChoice, Connection conn) {
        System.out.println("Scanning for wildlife...");

        System.out.print("Enter the name of the national park: ");
        String parkName = scanChoice.nextLine();

        String sql = "SELECT w.wildlifeName, w.species " +
                "FROM Wildlife w " +
                "JOIN NationalParks np ON w.parkOfLocation = np.parkName " +
                "WHERE np.parkName = ?";

        try {
            PreparedStatement wildlifeStatement = conn.prepareStatement(sql);
            wildlifeStatement.setString(1, parkName);

            ResultSet wildlifeResults = wildlifeStatement.executeQuery();

            boolean wildlifeFound = false;
            System.out.println("Wildlife found in " + parkName + ":");
            while (wildlifeResults.next()) {
                wildlifeFound = true;
                String wildlifeName = wildlifeResults.getString("wildlifeName");
                String species = wildlifeResults.getString("species");
                System.out.println("- " + wildlifeName + " (" + species + ")");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void checkEntryFee(Scanner scanChoice, Connection conn) {
        System.out.println("Checking entry fees...");

        try {
            System.out.print("Enter the name of the national park: ");
            String parkName = scanChoice.nextLine();

            String sql = "SELECT entryFee FROM NationalParks WHERE parkName = ?";

            PreparedStatement feeStatement = conn.prepareStatement(sql);
            feeStatement.setString(1, parkName);

            ResultSet feesResult = feeStatement.executeQuery();

            if (feesResult.next()) {
                double fee = feesResult.getDouble("entryFee");

                System.out.println("The entry fee for " + parkName + " is $" + fee);
            } else {
                System.out.println("Park not found. Check the name and try again.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        ;
    }

};
