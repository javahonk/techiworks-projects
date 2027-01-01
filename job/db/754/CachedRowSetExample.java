import java.sql.Connection;
import java.sql.DriverManager;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

public class CachedRowSetExample {
    public static void main(String[] args) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "password");
        CachedRowSet rows = RowSetProvider.newFactory().createCachedRowSet();
        rows.setCommand("SELECT * FROM users");
        rows.execute(conn);
        conn.close();

        System.out.println("connection closed: " + conn.isClosed());
        while (rows.next()) {
            System.out.println("User ID: " + rows.getInt("id") + ", Username: " + rows.getString("username"));
        }
    }
}
