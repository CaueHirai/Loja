/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;

/**
 *
 * @author aluno
 */
public class Usuario {
    private int codigo, numero;
    private String nome, login, senha, cep, cidade, bairro, rua, UF;
    private Timestamp dataCad;

    public int getCodigo() {
        return codigo;
    }
    
    public void setDataCad(Timestamp DataCad) {
        this.dataCad = DataCad;
    }
    public Timestamp getDataCad() {
        return dataCad;
    }
    
    public void setDataCad(String DataCad) {
        String[] v;
        if(DataCad.contains("-"))
            this.setDataCad(Timestamp.valueOf(DataCad+" 0:0:0"));
        else{
            v=DataCad.split("/");
            this.setDataCad(Timestamp.valueOf(v[2]+"-"+v[1]+"-"+v[0]+" 0:0:0"));
        
        }
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public void setCodigo(String codigo) {
        if((codigo==null) || ( codigo.trim().length()==0))
            this.setCodigo(-1);
        else
            this.setCodigo(Integer.parseInt(codigo));
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getUF() {
        return UF;
    }

    public void setUF(String UF) {
        this.UF = UF;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    public void setNumero(String numero) {
        setNumero(Integer.parseInt(numero));
    }
    
    
}
