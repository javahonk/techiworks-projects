package com.example.shop;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @GetMapping("/orders/{id}")
    void order(@PathVariable long id, HttpServletResponse response) throws IOException {
        response.sendError(404, "no order " + id);
    }

    @GetMapping("/export")
    void export(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.getWriter().write("id;city\n");
        for (int row = 1; row <= 3; row++) {
            response.getWriter().write(line(row));
            response.getWriter().flush();
        }
    }

    private String line(int row) {
        if (row == 2) {
            throw new IllegalStateException("row 2 cannot be read");
        }
        return row + ";Rome\n";
    }
}
