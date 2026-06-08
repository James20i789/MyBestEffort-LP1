/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controllers;

import DAO.MascotaDaoIMPL;
import INTERFACE.IMascotas;
import MODEL.Mascota;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 *
 * @author James Rios
 */
@WebServlet(name = "MascotaController", urlPatterns = {"/MascotaController"})
public class MascotaController extends HttpServlet {

    // LLAMADA GLOBAL
    private final IMascotas mDAO = new MascotaDaoIMPL();
    private final Gson gson = new Gson();

    // PROCESS REQUEST DIRECT FOR CONECTION WITH OUR API PLATAFORM - POSTMAN
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MascotaController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MascotaController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // DoGET RECIBIR EL PARÁMETRO
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
        String action = request.getParameter("action");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

       
    }

    // DoPost CAPTURA LOS DATOS
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
        
    }

    // LISTAR MASCOTAS
    private void listarMascotas(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        List<Mascota> mascotas = mDAO.listarTodo(); // ENVÍO DE DATOS A POSTMAN
        response.getWriter().print(gson.toJson(mascotas)); // RECEPCIÓN DE DATOS A POSTMAN
    }

    // INSERTAR MASCOTA
    private void insertarMascota(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Mascota m = new Mascota();
        m.setNombre(request.getParameter("nombre"));
        m.setEspecie(request.getParameter("especie"));
        m.setEdad(Integer.parseInt(request.getParameter("edad")));
        m.setNombreDueno(request.getParameter("nombre_dueno"));

        boolean result = mDAO.insertar(m);
        if (result) {
            response.getWriter().print(gson.toJson("MASCOTA REGISTRADA CORRECTAMENTE"));
        } else {
            response.getWriter().print(gson.toJson("|ERROR| No se logró registrar la mascota"));
        }
    }

    // BUSCAR MASCOTA POR ID
    private void buscarMascota(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id_mascota"));
        Mascota m = mDAO.buscarPorId(id); // ENVÍO DE DATOS A POSTMAN
        response.getWriter().print(gson.toJson(m)); // RECEPCIÓN DE DATOS A POSTMAN
    }
    // DESCRIPCIÓN BREVE DEL RECOJO DE DATOS
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
