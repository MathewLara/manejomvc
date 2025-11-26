package com.mathew.aplicacionweb.manejomvc.controlador;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.mathew.aplicacionweb.manejomvc.modelo.Rectangulo;

/*
 * Author: Mathew Lara
 * Fecha y version: 25/11/2025 version: 1.0
 * Descripcion: Este Servlet actua como el CONTROLADOR de la aplicacion (MVC).
 * Recibe todas las peticiones desde el index.jsp, procesa la accion solicitada
 * (agregar o listar variables), crea los objetos del modelo y redirige a la vista correspondiente.
 */
@WebServlet(name = "ServletControlador", urlPatterns = {"/ServletControlador"})
public class ServletControlador extends HttpServlet {

    // Metodo principal que procesa tanto peticiones GET como POST
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recuperamos el parametro "accion" enviado desde los links del index
        String accion = request.getParameter("accion");

        // Creamos tres objetos Rectangulo diferentes para probar los alcances
        Rectangulo rectanguloRequest = new Rectangulo(2, 1);
        Rectangulo rectanguloSession = new Rectangulo(3,4);
        Rectangulo rectanguloApplication = new Rectangulo(5,6);

        // Caso 1: Si la accion es "agregarVariables"
        if("agregarVariables".equals(accion)){
            // Guardamos el primer rectangulo en el alcance REQUEST (peticion)
            request.setAttribute("rectanguloRequest", rectanguloRequest);

            // Guardamos el segundo rectangulo en el alcance SESSION (sesion de usuario)
            HttpSession sesion = request.getSession();
            sesion.setAttribute("rectanguloSession", rectanguloSession);

            // Guardamos el tercer rectangulo en el alcance APPLICATION (toda la aplicacion)
            ServletContext application = this.getServletContext();
            application.setAttribute("rectanguloApplication", rectanguloApplication);

            // Enviamos un mensaje de confirmacion y regresamos al index
            request.setAttribute("mensaje", "Las variables fueron agregadas");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
        // Caso 2: Si la accion es "listarVariables"
        else if("listarVariables".equals(accion)){
            // Redirigimos a la vista interna que muestra todos los alcances
            // Esta vista esta protegida dentro de WEB-INF
            request.getRequestDispatcher("WEB-INF/alcanceVariables.jsp").forward(request, response);
        }
        // Caso 3: Si no hay accion (Link sin parametros)
        else {
            // Verificamos si ya existe el rectangulo en la sesion
            HttpSession sesion = request.getSession();
            Object rectanguloSesion = sesion.getAttribute("rectanguloSession");

            if (rectanguloSesion != null) {
                // Si existe, lo preparamos para enviarlo a la vista de despliegue
                request.setAttribute("rectangulo", rectanguloSesion);
                request.getRequestDispatcher("vistas/desplegarVariables.jsp").forward(request, response);
            } else {
                // Si no existe, enviamos un mensaje de error y regresamos al index
                request.setAttribute("mensaje", "Acción no proporcionada o desconocida");
                request.getRequestDispatcher("index.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}