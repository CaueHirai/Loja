/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package view;

import controller.ItemDAO;
import controller.ProdutoDAO;
import controller.VendaDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Connection;
import java.util.HashMap;
import model.Banco;
import model.Item;
import model.Produto;
import model.Venda;

/**
 *
 * @author caueh
 */
@WebServlet(name = "Finalizar", urlPatterns = {"/Finalizar"})
public class Finalizar extends HttpServlet {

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
        HashMap<Integer, Integer> carrinho;
        Banco banco = null;
        ItemDAO dao;
        ProdutoDAO prodDAO;
        Produto prod;
        Item item;
        VendaDAO vendaDAO;
        Venda venda;
        int codVen, codUser;
        Double precofinal = 0.0;
        
        try {
            sessao = request.getSession(true);
            carrinho = (HashMap<Integer, Integer>) sessao.getAttribute("carrinho");
            codUser = (int) sessao.getAttribute("logado");
            item = new Item();
            prodDAO = new ProdutoDAO();
            prod = new Produto();
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Commit </title>");
            out.println("</head>");
            out.println("<body>");
            if (carrinho == null) {
                out.println("Carrinho vazio.");
            } else {
                banco = new Banco();
                dao = new ItemDAO();
                vendaDAO = new VendaDAO();
                venda = new Venda();

                Banco.conexao.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                Banco.conexao.setAutoCommit(false);

                try{
                    for(Integer codigo : carrinho.keySet()){
                        prod = prodDAO.get(codigo);
                        precofinal += prod.getPreco() * carrinho.get(codigo);
                    }

                    venda.setCodcli(codUser);
                    venda.setTotal(precofinal);

                    codVen = vendaDAO.gravar(venda);

                    for(Integer codigo : carrinho.keySet()){
                        prod = prodDAO.get(codigo);
                        
                        item.setCodProduto(codigo);
                        item.setCodVenda(codVen);
                        item.setPrecoUnit(prod.getPreco());
                        item.setQtde(carrinho.get(codigo));
                        
                        dao.gravar(item);
                        
                        prodDAO.reduzirEstoque(codigo, carrinho.get(codigo));
                    }
                    
                    Banco.conexao.commit();
                    Banco.conexao.setAutoCommit(true);
                    Banco.conexao.close();
                }catch (Exception ex) {
                    Banco.conexao.rollback();
                    Banco.conexao.close();
                    throw new Exception("Erro ao efetivar compra: " + ex.getMessage());
                }
                
            }
            
            

            sessao.setAttribute("carrinho", null);

            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Finalizar</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Compra finalizada!</h1>");
            out.println("</body>");
            out.println("</html>");
        } catch (Exception ex) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Meio</title>");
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
