/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import model.Banco;
import model.Produto;
import model.ICRUD;

/**
 *
 * @author prampero
 */
public class ProdutoDAO implements ICRUD<Produto> {
    
    @Override
    public int gravar(Produto obj) throws Exception {
        Banco banco;
        int qtde = 0;
        int n = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into produto(descricao,imagem,coddep,qtde,preco) values (?,?,?,?,?)");
            banco.comando.setString(1, obj.getDescricao());
            banco.comando.setInt(3, obj.getCoddep());
            banco.comando.setInt(4, obj.getQtde());
            banco.comando.setDouble(5, obj.getPreco());
            banco.comando.setString(2, obj.getImagem());
            qtde = banco.comando.executeUpdate();
            banco.comando.clearParameters();

            banco.comando = Banco.conexao.prepareStatement("Select codigo from produto where descricao=? order by 1 desc");
            banco.comando.setString(1, obj.getDescricao());

            banco.tabela = banco.comando.executeQuery();
            if (banco.tabela.next()) {
                obj.setCodigo(banco.tabela.getInt(1));
            } else {
                throw new Exception(" Erro ao capturar Produto cadastrado.");
            }
            Banco.conexao.close();
            return (qtde);

        } catch (Exception ex) {
            throw new Exception("Erro ao gravar() Produto: " + ex.getMessage());
        }
    }
    
    public Produto get(int codigo) throws Exception {
        Banco banco;
        Produto prod = null;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement(
            "Select descricao, preco, imagem, coddep from produto where codigo = ?");
            banco.comando.setInt(1, codigo);
            banco.tabela = banco.comando.executeQuery();
            if(banco.tabela.next()){
                prod = new Produto();
                prod.setDescricao(banco.tabela.getString(1));
                prod.setCodigo(codigo);
                prod.setPreco(banco.tabela.getDouble(2));
                prod.setImagem(banco.tabela.getString(3));
                prod.setCoddep(banco.tabela.getInt(4));
            }
            return (prod);
        } catch (Exception ex) {
            throw new Exception("Erro ao pegar informações do produto: " + ex.getMessage());
        }
    }

    
    @Override
    public int alterar(Produto obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update produto set descricao=?, coddep=?, qtde=?, preco=?, imagem=? where codigo =?");
            banco.comando.setString(1, obj.getDescricao());
            banco.comando.setInt(2, obj.getCoddep());
            banco.comando.setInt(3, obj.getQtde());
            banco.comando.setDouble(4, obj.getPreco());
            banco.comando.setString(5, obj.getImagem());
            banco.comando.setInt(6, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar Produto: " + ex.getMessage());
        }
    }
    
    public int reduzirEstoque(int cod, int qtde) throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update produto set qtde=qtde-? where codigo =?");
            banco.comando.setInt(1, qtde);
            banco.comando.setInt(2, cod);
;
            qtde = banco.comando.executeUpdate();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao reduzir quantidade de produtos no estoque: " + ex.getMessage());
        }
    }

    @Override
    public int remover(Produto obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from produto where codigo =?");
            banco.comando.setInt(1, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao remover Produto: " + ex.getMessage());
        }
    }

    @Override
    public ResultSet listar() throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            // cria um resultset navegável
            banco.comando = Banco.conexao.prepareStatement("Select codigo,descricao,preco,qtde,imagem from produto order by 1", ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            banco.tabela = banco.comando.executeQuery();
            return (banco.tabela);
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }
    
    public ResultSet listar(int coddep) throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            // cria um resultset navegável
            banco.comando = Banco.conexao.prepareStatement("Select codigo,descricao,preco,qtde,imagem from produto where coddep=? order by codigo", ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            banco.comando.setInt(1, coddep);
            banco.tabela = banco.comando.executeQuery();
            return (banco.tabela);
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }

}
