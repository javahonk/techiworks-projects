package com.example.orders;

import jakarta.annotation.Resource;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;

/** Asks the datasource for a connection, in the same way as the real program. */
@WebServlet("/dbtest")
public class DbTestServlet extends HttpServlet {

    @Resource(lookup = "java:jboss/datasources/OrdersDS")
    private DataSource dataSource;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/plain;charset=UTF-8");
        try (Connection connection = dataSource.getConnection()) {
            response.getWriter().println("Connected: " + connection.isValid(5));
        } catch (SQLException e) {
            log("Database test failed", e);
            response.getWriter().println("Not connected, see the server log");
        }
    }
}
