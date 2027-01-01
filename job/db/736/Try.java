import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.util.*;

public class Try {
    public static void main(String[] args) throws Exception {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "password")) {
            try (Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery("SELECT username, active, NULL AS age FROM users WHERE id = 1")) {
    rs.next();
    String name = rs.getString("username");   // VARCHAR
    boolean active = rs.getBoolean("active"); // BOOLEAN
    int age = rs.getInt("age");               // NULL in the database
    System.out.println(name + " " + active);
    System.out.println("age " + age + ", was it NULL? " + rs.wasNull());
}

        }
    }
}