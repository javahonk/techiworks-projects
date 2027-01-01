import javax.sql.rowset.WebRowSet;
import javax.sql.rowset.RowSetProvider;
import java.io.StringWriter;

public class WebRowSetExample {
    public static void main(String[] args) throws Exception {
        WebRowSet webRowSet = RowSetProvider.newFactory().createWebRowSet();
        webRowSet.setUrl("jdbc:mysql://localhost:3306/testdb");
        webRowSet.setUsername("root");
        webRowSet.setPassword("password");
        webRowSet.setCommand("SELECT * FROM users");
        webRowSet.execute();

        StringWriter writer = new StringWriter();
        webRowSet.writeXml(writer);
        System.out.println(writer.toString());
    }
}
