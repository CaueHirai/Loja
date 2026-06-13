/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package view;

import controller.DepartamentoDAO;
import controller.ProdutoDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Produto;
import java.sql.ResultSet;
import java.util.HashMap;
import model.Departamento;


/**
 *
 * @author aluno
 */
@WebServlet(name = "Departamento2", urlPatterns = {"/Departamento2"})
public class Departamento2 extends HttpServlet {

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

        ProdutoDAO objDAO;
        Produto obj;
        HttpSession sessao;
        HashMap<Integer, Integer> carrinho;
        DepartamentoDAO dptDAO;
        Departamento dpt;
        
        try {
            obj = new Produto();
            objDAO = new ProdutoDAO();
            dptDAO = new DepartamentoDAO();
            int qtde;
            
            dpt = dptDAO.get(1);
            sessao = request.getSession(true);
            ResultSet tabela = objDAO.listar(1);
            
            carrinho = (HashMap<Integer, Integer>) sessao.getAttribute("carrinho");
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>"+ dpt.getNome() +"</title>");
            out.println("<link rel=\"stylesheet\" href=\"/CaueDeSouzaHirai_e_MiguelMascariniValhiente/css/style.css\">");
            out.println("</head>");
            out.println("<body>");
            out.println("<h2>Departamento "+ dpt.getNome() +"!</h2>");
            out.println("<table>");
                        
            int contador = 0;
            while(tabela.next()){
                
                if(contador%3 == 0) out.println("<tr>");
                
                out.println("<td>");
                
                out.println("<form action='Controlador' method='POST'>");
                out.println("<img src='imagem//"+tabela.getString(5)+"' width='200px' name='id'>");
                out.println("<p>"+ tabela.getString(2) +"</p>");
                out.println("<p>R$"+ tabela.getDouble(3) +"</p>");
                if(carrinho != null && carrinho.containsKey(tabela.getInt(1))){
                    qtde = carrinho.get(tabela.getInt(1));
                }else{
                    qtde = 0;
                }
                out.println("<p>Estoque:</p> <p id='qtdeEstoque'>"+ (tabela.getInt(4) - qtde) +"</p>");
                out.println("Qtde: <input type='number' id='qtde' name='qtde' value='1' min='1'><br>");
                out.println("<input type='hidden' name='cod' value='"+ tabela.getInt(1) +"'>");
                out.println("<input type='submit' name='b1' value='Adicionar ao carrinho'/>");
                out.println("</form>");
                out.println("</td>");
                
                if(contador%3 == 2) out.println("</tr>");
                contador++;
            }            
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        } catch (Exception ex) {
            out.println("Erro no departamento 2: " + ex.getMessage());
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
