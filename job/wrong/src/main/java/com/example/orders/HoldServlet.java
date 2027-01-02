package com.example.orders;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;
@WebServlet("/hold")
public class HoldServlet extends HttpServlet {
    protected void doGet(HttpServletRequest q, HttpServletResponse r) throws java.io.IOException {
        try (Connection c = ((DataSource) new InitialContext().lookup("java:jboss/datasources/SmallDS")).getConnection()) { Thread.sleep(25000); r.getWriter().println("done"); }
        catch (Exception e) { r.getWriter().println(e); }
    }
}
