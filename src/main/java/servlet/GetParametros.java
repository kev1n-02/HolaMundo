package servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/parametros")
public class GetParametros extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        // Obtener los parámetros de la solicitud
        /*String id = req.getParameter("id");
        int ide= Integer.parseInt(id);
        float valor= Float.parseFloat(id);*/
        int id = Integer.parseInt(req.getParameter("id"));

        // Inicializamos el objeto PrintWriter
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title> hola </title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Tu ID: " + id + "</h1>");
        out.println("</body>");
        out.println("</html>");
    }
}
