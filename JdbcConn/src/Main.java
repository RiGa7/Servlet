import java.sql.*;
import java.util.Scanner;

public class Main {

    private static final String url = "jdbc:mysql://localhost:3306/mydb";
    private static final String Uname = "root";
    private static final String pass = "root";

    public static void main(String[] args) {
        try {
//          Loads the MySQL JDBC driver so Java can talk to the MySQL database.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        try {
            Connection conn = DriverManager.getConnection(url, Uname, pass);
            //to execute sql query Statement interface is required
            Statement stmt = conn.createStatement();
            String query = "select * from students;";

//            <<------------------- ResultSet ------------------------>>

            /*
                1.ResultSet interface is used to store and access the data returned from a SQL query (usually a SELECT statement).
                2.The ResultSet works like a cursor pointing to rows in the result table. Initially, it points before the first row.
                    You need to call next() to move to the first row and iterate through the rest.
            */

            ResultSet resultSet = stmt.executeQuery(query);
            /*
            stmt.executeQuery(query) runs the SQL SELECT * FROM students;
            The result (data returned from the query) is stored in the ResultSet object.

                | Term            | Description                                                                       |
                | --------------- | --------------------------------------------------------------------------------- |
                | `ResultSet`     |    Iterface (in `java.sql`)                                                       |
                | `resultSet`     |    Reference variable of type `ResultSet`                                         |
                | Object returned |    Actual object (of a class implementing `ResultSet`) created by the JDBC driver |

            */

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                double marks = resultSet.getDouble("marks");
                System.out.println("id : " + id + " name: " + name + " marks: " + marks);
            }
/*  <<------------- Why to use prepared statement -------------------->>

    It's safer (avoids SQL injection)
    It's more efficient for repeated queries
    <<---------------------- SQL Injection -------------------------->>
    is a security vulnerability that allows an attacker to interfere with the queries
    an application makes to its database. It typically occurs when user input is directly included
    in SQL statements without proper validation or escaping.
    Example of a vulnerable query using Statement:
    If a user enters: username: ' OR '1'='1
    password: anything
    The query becomes:
            SELECT * FROM users WHERE username = '' OR '1'='1' AND password = 'anything';
            Here, '1'='1' always evaluates to true, so the attacker gets access without a valid password.

    <<----------- Solution: Use PreparedStatement ------------------->>
             * PreparedStatements prevent SQL injection by:
             * - Separating SQL code from data
             * - Escaping user input automatically
             *
             * Example (safe):
             *
             *     String query = "SELECT * FROM users WHERE username = ?";
             *     PreparedStatement pstmt = conn.prepareStatement(query);
             *     pstmt.setString(1, userInput);
             *     ResultSet rs = pstmt.executeQuery();
             *
             * Now, userInput is treated strictly as a string, not executable SQL.
             *
             * Always use PreparedStatements or ORM frameworks to safely interact with databases.
             */


            query = "insert into students (name, marks, age) values(?,?,?)";
            /*
                conn is your active connection to the database.
                prepareStatement(...) tells JDBC to pre-compile this SQL query (with ? placeholders).
                It returns a PreparedStatement object (pst) that you can use to:
                            1. Bind parameters      2.Execute the query
             */
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter name, marks and age: ");
            String name = sc.nextLine();
            double marks = sc.nextDouble();
            int age = sc.nextInt();

            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1,name);
            pst.setDouble(2, marks);
            pst.setInt(3,age);
            System.out.println("Rows inserted : "+ pst.executeUpdate());

            resultSet = stmt.executeQuery("SELECT * FROM STUDENTS");
            while(resultSet.next()){
                System.out.println("id : " +  resultSet.getInt("id") + " name: " + resultSet.getString("name") + " age : " +resultSet.getInt("age")+ " marks: " + resultSet.getDouble("marks"));

            }
            conn.close();

        } catch (SQLException e) {
            System.out.println("There's an error : " + e.getMessage());
        }
    }

    static void ShowAll(Connection conn){
        String query = "select * from students;";

        ResultSet resultSet
    }
}