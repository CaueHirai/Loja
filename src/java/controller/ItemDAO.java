/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import model.Banco;
import model.Item;
import model.ICRUD;

/**
 *
 * @author prampero
 */
public class ItemDAO implements ICRUD<Item> {
    
    @Override
    public int gravar(Item obj) throws Exception {
        Banco banco;
        int qtde = 0;
        int n = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into item(qtde,codProduto,codVenda,precoUnit) values (?,?,?,?)");
            banco.comando.setInt(1, obj.getQtde());
            banco.comando.setInt(2, obj.getCodProduto());
            banco.comando.setInt(3, obj.getCodVenda());
            banco.comando.setDouble(4, obj.getPrecoUnit());

            qtde = banco.comando.executeUpdate();
            banco.comando.clearParameters();

            return (qtde);

        } catch (Exception ex) {
            throw new Exception("Erro ao gravar() Item: " + ex.getMessage());
        }
    }

    
    @Override
    public int alterar(Item obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update item set qtde=?, codProduto=?, codVenda=?, precoUnit=? where codigo=?");
            banco.comando.setInt(1, obj.getQtde());
            banco.comando.setInt(2, obj.getCodProduto());
            banco.comando.setInt(3, obj.getCodVenda());
            banco.comando.setDouble(4, obj.getPrecoUnit());
            banco.comando.setInt(5, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar Item: " + ex.getMessage());
        }
    }

    @Override
    public int remover(Item obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from item where codigo =?");
            banco.comando.setInt(1, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao remover Item: " + ex.getMessage());
        }
    }

    @Override
    public ResultSet listar() throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            // cria um resultset navegável
            banco.comando = Banco.conexao.prepareStatement("Select * from item order by 1 ", ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            banco.tabela = banco.comando.executeQuery();
            return (banco.tabela);
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }

}
