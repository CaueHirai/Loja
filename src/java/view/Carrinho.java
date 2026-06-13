/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package view;

import controller.ProdutoDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Produto;
import java.util.HashMap;

/**
 *
 * @author aluno
 */
@WebServlet(name = "Carrinho", urlPatterns = {"/Carrinho"})
public class Carrinho extends HttpServlet {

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
        HashMap<Integer, Integer> carrinho;
        Produto item;
        ProdutoDAO objDAO;
        double precoTotal = 0;

        try {            
            sessao = request.getSession(true);
            objDAO = new ProdutoDAO();

            carrinho = (HashMap<Integer, Integer>) sessao.getAttribute("carrinho");
            if (carrinho == null) {
                carrinho = new HashMap<>();
            }

            logado = (Integer) sessao.getAttribute("logado");
            if (logado < 0) {
                request.getRequestDispatcher("login.html").forward(request, response);
            }

            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Cadastrar</title>");
            out.println("</head>");
            out.println("<body>");
            if (carrinho.isEmpty()) {
                out.println("<h1>O carrinho está vazio!</h1>");
                out.println("<a href=\"Meio\" target='principal'>Volte para as compras!</a>");
            } else {
                out.println("<div class='todo' style='display: flex; flex-direction: row-reversed; justify-content: space-around'>");
                out.println("<div class='prods'>");
                for (Integer cod : carrinho.keySet()) {
                    if(carrinho.get(cod) == 0 || carrinho.get(cod) == null) continue;
                    item = objDAO.get(cod); // Retorna um objeto produto pegando o código
                    precoTotal += item.getPreco() * carrinho.get(cod);
                    
                    out.println("<form id='itensCarrinho' action='Controlador' method='POST'>");
                    out.println("<img src='images//bolas/fig"+item.getImagem()+".jpg' width='200px' name='id'>");
                    out.println("<p>"+ item.getDescricao() +"</p>");
                    out.println("<p>R$"+ item.getPreco() +"</p>");
                    out.println("<p>Quantidade: "+ carrinho.get(cod) +"</p>");
                    out.println("<input type='hidden' name='cod' value='"+ item.getCodigo() +"'>");
                    out.println("<input type='submit' name='b1' value='Remover do carrinho'/>");
                    out.println("</form>");
                }
                out.println("</div>");
                out.println("<form action='Controlador' method='POST'>");
                out.println("<h2>Preço final da compra: R$"+precoTotal+"</h2>");
                out.println("<input type='submit' name='b1' value='finalizar'>");
                out.println("</form>");
                out.println("</div>");
            }
            out.println("</body>");
            out.println("</html>");
        } catch (Exception ex) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Cadastrar</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Erro: " + ex.getMessage() + "</h1>");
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
