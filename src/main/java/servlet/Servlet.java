package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

@WebServlet("/holaServlet")
public class Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        String saludo = req.getParameter("saludo");
        String nombre = req.getParameter("nombre");

        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Hola Mundo</title></head>");
        out.println("<body>");
        out.println("<h1>Hola Mundo Servlet</h1>");
        out.println("<h2>Saludando: " + saludo + " " + nombre + "</h2>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            // Obtener datos del formulario
            String nombre = req.getParameter("Nombre");
            String apellido = req.getParameter("Apellido");
            String direccion = req.getParameter("Direccion");
            String cedula = req.getParameter("Cedula");

            // Obtener los 3 campos de la fecha
            int dia = Integer.parseInt(req.getParameter("dia"));
            int mes = Integer.parseInt(req.getParameter("mes"));
            int anio = Integer.parseInt(req.getParameter("anio"));

            // Crear fecha de nacimiento y calcular edad
            LocalDate fechaNacimiento = LocalDate.of(anio, mes, dia);
            LocalDate hoy = LocalDate.now();
            Period edad = Period.between(fechaNacimiento, hoy);
            long diasVividos = ChronoUnit.DAYS.between(fechaNacimiento, hoy);

            // Generar salida HTML
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Datos del formulario</title></head>");
            out.println("<body>");
            out.println("<h1>Datos recibidos del formulario:</h1>");
            out.println("<p><strong>Nombre:</strong> " + nombre + "</p>");
            out.println("<p><strong>Apellido:</strong> " + apellido + "</p>");
            out.println("<p><strong>Dirección:</strong> " + direccion + "</p>");
            out.println("<p><strong>Cédula:</strong> " + cedula + "</p>");
            out.println("<p><strong>Fecha de nacimiento:</strong> " + dia + "/" + mes + "/" + anio + "</p>");
            out.println("<p><strong>Edad:</strong> " + edad.getYears() + " años</p>");
            out.println("<p><strong>Días vividos:</strong> " + diasVividos + " días</p>");
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error al procesar los datos. Verifica que los campos del día, mes y año sean correctos.</p>");
        }
    }
}
