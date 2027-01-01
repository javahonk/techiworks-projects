import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;

public class JdbcRowSetExample {
    public static void main(String[] args) throws Exception {
        JdbcRowSet jdbcRowSet = RowSetProvider.newFactory().createJdbcRowSet();
        jdbcRowSet.setUrl("jdbc:mysql://localhost:3306/testdb");
        jdbcRowSet.setUsername("root");
        jdbcRowSet.setPassword("password");
        jdbcRowSet.setCommand("SELECT * FROM users");
        jdbcRowSet.execute();

        while (jdbcRowSet.next()) {
            System.out.println("User ID: " + jdbcRowSet.getInt("id") + ", Username: " + jdbcRowSet.getString("username"));
        }
    }
}
