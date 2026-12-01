package servlets;

import java.io.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/headers")
public class HeadersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Cabeçalhos da Requisição</h2>");
        Enumeration<String> headers = request.getHeaderNames();
        while (headers.hasMoreElements()) {
            String header = headers.nextElement();
            String value = request.getHeader(header);
            out.println(header + ": " + value + "<br>");
        }

        out.println("<br>IP do cliente: " + request.getRemoteAddr());
        out.println("<br>Versão do protocolo: " + request.getProtocol());
    }
}
