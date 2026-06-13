/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import model.Banco;
import model.Usuario;
import model.ICRUD;

/**
 *
 * @author prampero
 */
public class UsuarioDAO implements ICRUD<Usuario> {
    
    @Override
    public int gravar(Usuario obj) throws Exception {
        Banco banco;
        int qtde = 0;
        int n = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into cliente(nome,login,senha, cidade, bairro, rua, numero) values (?,?,?,?,?,?,?)");
            banco.comando.setString(1, obj.getNome());
            banco.comando.setString(2, obj.getLogin());
            banco.comando.setString(3, obj.getSenha());
            banco.comando.setString(4, obj.getCidade());
            banco.comando.setString(5, obj.getBairro());
            banco.comando.setString(6, obj.getRua());
            banco.comando.setInt(7, obj.getNumero());
            qtde = banco.comando.executeUpdate();
            banco.comando.clearParameters();

            Banco.conexao.close();
            return (qtde);

        } catch (Exception ex) {
            throw new Exception("Erro ao gravar() Usuario: " + ex.getMessage());
        }
    }

    
    @Override
    public int alterar(Usuario obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update cliente set nome=?, login=?, senha=?, cidade=?, bairro=?, rua=?, numero=? where codigo =?");
            banco.comando.setString(1, obj.getNome());
            banco.comando.setString(2, obj.getLogin());
            banco.comando.setString(3, obj.getSenha());
            banco.comando.setString(4, obj.getCidade());
            banco.comando.setString(5, obj.getBairro());
            banco.comando.setString(6, obj.getRua());
            banco.comando.setInt(7, obj.getNumero());
            banco.comando.setInt(8, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar Usuario: " + ex.getMessage());
        }
    }

    @Override
    public int remover(Usuario obj) throws Exception {
        Banco banco;
        int qtde = 0;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from cliente where codigo =?");
            banco.comando.setInt(1, obj.getCodigo());
            qtde = banco.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao remover Usuario: " + ex.getMessage());
        }
    }

    @Override
    public ResultSet listar() throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            // cria um resultset navegável
            banco.comando = Banco.conexao.prepareStatement("Select * from cliente order by 1 ", ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            banco.tabela = banco.comando.executeQuery();
            return (banco.tabela);
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }
    
    public int verificar(String nome, String senha) throws Exception{
        Banco banco;
        try{
            banco = new Banco();
            banco.comando = banco.conexao.prepareStatement("Select codigo from cliente where login = ? and senha = ?");
            banco.comando.setString(1, nome);
            banco.comando.setString(2, senha);
            banco.tabela = banco.comando.executeQuery();
            if(banco.tabela.next()){
                return(banco.tabela.getInt(1));
            }else{
                return -1;
            }
            
        }catch(Exception ex){
            throw new Exception("Erro ao verificar se usuário cadastrado: " + ex.getMessage());
        }
    }

}
