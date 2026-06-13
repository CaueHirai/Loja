/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package view;

import controller.DepartamentoDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Departamento;
import java.sql.ResultSet;

/**
 *
 * @author aluno
 */
@WebServlet(name = "SecaoDepartamentos", urlPatterns = {"/SecaoDepartamentos"})
public class SecaoDepartamentos extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        
        HttpSession sessao;
        Integer logado;
        String nome;
        DepartamentoDAO dptDAO;
        Departamento dpt;
        
        try{
            sessao = request.getSession(true);
            dptDAO = new DepartamentoDAO();
            dpt = new Departamento();
            ResultSet tabela = dptDAO.listar();
            
            if(sessao.getAttribute("logado") == null){
                sessao.setAttribute("logado", -1);
            }
            
            logado = (Integer) sessao.getAttribute("logado");
            nome = (String) sessao.getAttribute("nome");
            
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Departamento</title>");
            out.println("<link rel=\"stylesheet\" href=\"/CaueDeSouzaHirai_e_MiguelMascariniValhiente/css/style.css\">");
            out.println("</head>");
            out.println("<body bgcolor='#4169E1'>");
            
            if(logado > -1){
                out.println("<h2>Olá, "+ nome +"!</h2> <br>");
            }else{
                out.println("<h2>Sem login </h2> <br>");
            }
            
            int contador = 1;
            
            while(tabela.next()){
                out.println("<a class='departamento' href=\"Departamento"+contador+"\" target=\"principal\"> "+ tabela.getString(1) +"</a> <br>");                
                contador++;
            }
            
            out.println("</body>");
            out.println("</html>");
        }
        catch(Exception ex){
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Controlador</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Controlador at " + ex.getMessage() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
