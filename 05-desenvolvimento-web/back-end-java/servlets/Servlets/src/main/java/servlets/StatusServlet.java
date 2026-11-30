package servlets;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/status")
public class StatusServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String codeStr = request.getParameter("code");
        int code = 200;

        try {
            code = Integer.parseInt(codeStr);
        } catch (Exception e) {
            code = 400;
        }

        response.setStatus(code);
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>Status HTTP retornado: " + code + "</h2>");
    }
}
