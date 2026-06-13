/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import model.Banco;
import model.Departamento;
import model.ICRUD;

/**
 *
 * @author prampero
 */
public class DepartamentoDAO implements ICRUD<Departamento> {
    
    @Override
    public int gravar(Departamento obj) throws Exception {
        Banco banco;
        int qtde = 0;
        int n = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into departamento(nome) values(?)");
            banco.comando.setString(1, obj.getNome());

            qtde = banco.comando.executeUpdate();
            banco.comando.clearParameters();

            banco.comando = Banco.conexao.prepareStatement("Select codigo from departamento where nome=?");
            banco.comando.setInt(1, obj.getCodigo());

            banco.tabela = banco.comando.executeQuery();
            if (banco.tabela.next()) {
                obj.setCodigo(banco.tabela.getInt(1));
            } else {
                throw new Exception(" Erro ao capturar Departamento cadastrado.");
            }
            Banco.conexao.close();
            return (qtde);

        } catch (Exception ex) {
            throw new Exception("Erro ao gravar() Departamento: " + ex.getMessage());
        }
    }
    
    public Departamento get(int codigo) throws Exception {
        Banco banco;
        Departamento prod = null;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement(
            "Select nome from departamento where codigo = ?");
            banco.comando.setInt(1, codigo);
            banco.tabela = banco.comando.executeQuery();
            if(banco.tabela.next()){
                prod = new Departamento();
                prod.setNome(banco.tabela.getString(1));
                prod.setCodigo(codigo);
            }
            Banco.conexao.close();
            return (prod);
        } catch (Exception ex) {
            throw new Exception("Erro ao pegar informações do produto: " + ex.getMessage());
        }
    }
    
    @Override
    public int alterar(Departamento obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update departamento set nome=? where codigo=?");
            banco.comando.setString(1, obj.getNome());
            banco.comando.setInt(2, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar Departamento: " + ex.getMessage());
        }
    }

    @Override
    public int remover(Departamento obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from departamento where codigo =?");
            banco.comando.setInt(1, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao remover Departamento: " + ex.getMessage());
        }
    }

    @Override
    public ResultSet listar() throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            // cria um resultset navegável
            banco.comando = Banco.conexao.prepareStatement("Select nome,codigo from departamento order by nome", ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            banco.tabela = banco.comando.executeQuery();
            return (banco.tabela);
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }

}
