/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import model.Banco;
import model.Venda;
import model.ICRUD;

/**
 *
 * @author prampero
 */
public class VendaDAO implements ICRUD<Venda> {
    
    @Override
    public int gravar(Venda obj) throws Exception {
        Banco banco;
        int qtde = 0;
        int n = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into venda(codcli,total) values (?,?)");
            banco.comando.setInt(1, obj.getCodcli());
            banco.comando.setDouble(2, obj.getTotal());

            qtde = banco.comando.executeUpdate();
            banco.comando.clearParameters();

            banco.comando = Banco.conexao.prepareStatement("select codigo from venda where codcli=? and total=? order by datav desc limit 1");
            banco.comando.setInt(1, obj.getCodcli());
            banco.comando.setDouble(2, obj.getTotal());

            banco.tabela = banco.comando.executeQuery();
            if (banco.tabela.next()) {
                obj.setCodigo(banco.tabela.getInt(1));
            } else {
                throw new Exception(" Erro ao capturar Venda cadastrada.");
            }
            return (obj.getCodigo());

        } catch (Exception ex) {
            throw new Exception("Erro ao gravar venda: " + ex.getMessage());
        }
    }

    
    @Override
    public int alterar(Venda obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update venda set codcli=?, total=?, datav=? where codigo =?");
            banco.comando.setInt(1, obj.getCodcli());
            banco.comando.setDouble(2, obj.getTotal());
            banco.comando.setTimestamp(3, obj.getDatay());
            banco.comando.setInt(4, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar Venda: " + ex.getMessage());
        }
    }

    @Override
    public int remover(Venda obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from venda where codigo =?");
            banco.comando.setInt(1, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao remover Venda: " + ex.getMessage());
        }
    }

    @Override
    public ResultSet listar() throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            // cria um resultset navegável
            banco.comando = Banco.conexao.prepareStatement("Select * from venda order by 1 ", ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            banco.tabela = banco.comando.executeQuery();
            return (banco.tabela);
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }

}
