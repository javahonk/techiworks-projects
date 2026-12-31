package tickets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebServlet("/ticket")
public class TicketServlet extends HttpServlet {

    private static final Logger log = LogManager.getLogger(TicketServlet.class);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        log.debug("Ticket asked");
        String text = request.getParameter("seats");
        try {
            int seats = Integer.parseInt(text);
            log.info("Ticket sold, seats={}", seats);
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().println("Your seats: " + seats);
        } catch (NumberFormatException e) {
            log.warn("Seats is not a number", e);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "seats must be a number");
        }
    }
}
