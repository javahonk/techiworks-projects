import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;

public class JdbcRowSetExample {
    public static void main(String[] args) throws Exception {
        try (JdbcRowSet rows = RowSetProvider.newFactory().createJdbcRowSet()) {
            rows.setUrl("jdbc:mysql://localhost:3306/testdb");
            rows.setUsername("root");
            rows.setPassword("password");
            rows.setCommand("SELECT * FROM users");
            rows.execute();

            rows.last();                         // scroll to the end ...
            System.out.println("row " + rows.getRow() + ": " + rows.getString("username"));
            rows.first();                        // ... and back
            rows.updateString("username", "Anna");
            rows.updateRow();                    // goes straight to the table
            System.out.println("row " + rows.getRow() + ": " + rows.getString("username"));
        }
    }
}
