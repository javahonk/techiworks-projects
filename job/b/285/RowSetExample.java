import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.CachedRowSet;

public class RowSetExample {
    public static void main(String[] args) throws Exception {
        CachedRowSet rowSet = RowSetProvider.newFactory().createCachedRowSet();
        rowSet.setUrl("jdbc:mysql://localhost:3306/testdb");
        rowSet.setUsername("root");
        rowSet.setPassword("password");
        rowSet.setCommand("SELECT * FROM users");
        rowSet.execute();
        
        while (rowSet.next()) {
            System.out.println("User ID: " + rowSet.getInt("id") + ", Username: " + rowSet.getString("username"));
        }
    }
}
