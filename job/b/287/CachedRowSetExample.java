import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

public class CachedRowSetExample {
    public static void main(String[] args) throws Exception {
        CachedRowSet cachedRowSet = RowSetProvider.newFactory().createCachedRowSet();
        cachedRowSet.setUrl("jdbc:mysql://localhost:3306/testdb");
        cachedRowSet.setUsername("root");
        cachedRowSet.setPassword("password");
        cachedRowSet.setCommand("SELECT * FROM users");
        cachedRowSet.execute();

        while (cachedRowSet.next()) {
            System.out.println("User ID: " + cachedRowSet.getInt("id") + ", Username: " + cachedRowSet.getString("username"));
        }
    }
}
