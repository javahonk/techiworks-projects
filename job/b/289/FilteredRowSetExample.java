import java.sql.SQLException;
import javax.sql.RowSet;
import javax.sql.rowset.FilteredRowSet;
import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.Predicate;

public class FilteredRowSetExample {
    public static void main(String[] args) throws Exception {
        FilteredRowSet filteredRowSet = RowSetProvider.newFactory().createFilteredRowSet();
        filteredRowSet.setUrl("jdbc:mysql://localhost:3306/testdb");
        filteredRowSet.setUsername("root");
        filteredRowSet.setPassword("password");
        filteredRowSet.setCommand("SELECT * FROM users");
        filteredRowSet.execute();

        Predicate filter = new Predicate() {
            @Override
            public boolean evaluate(RowSet rs) {
                try {
                    return rs.getInt("id") > 1;
                } catch (SQLException e) {
                    e.printStackTrace();
                    return false;
                }
            }

            @Override
            public boolean evaluate(Object value, int column) throws SQLException {
                return false;
            }

            @Override
            public boolean evaluate(Object value, String columnName) throws SQLException {
                return false;
            }
        };

        filteredRowSet.setFilter(filter);

        while (filteredRowSet.next()) {
            System.out.println("User ID: " + filteredRowSet.getInt("id") + ", Username: " + filteredRowSet.getString("username"));
        }
    }
}
