package servlets;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/session")
public class SessionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nomeUsuario = "Visitante";
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("usuario")) {
                    nomeUsuario = c.getValue();
                    break;
                }
            }
        }

        if (nomeUsuario.equals("Visitante")) {
            Cookie novo = new Cookie("usuario", "X");
            novo.setMaxAge(3600); // 1 hora
            response.addCookie(novo);
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>Bem-vindo de volta, usuário " + nomeUsuario + "!</h2>");
    }
}
