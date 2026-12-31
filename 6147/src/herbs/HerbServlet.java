package herbs;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class HerbServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Properties herbs = new Properties();
        try (InputStream in = HerbServlet.class.getResourceAsStream("herbs.properties")) {
            herbs.load(in);
        }
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().println("Herb of the day: " + herbs.getProperty("today"));
    }
}
