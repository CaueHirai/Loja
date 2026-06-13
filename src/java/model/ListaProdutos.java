/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

/**
 *
 * @author aluno
 */
public class ListaProdutos {
    
    // A classe sem atributos servirá para retornar uma matriz 3x6 no formato
    //[[produtos dpt1],[produtos dpt2],[produtos dpt3]]
    // A lista poderá ser obtida através de um objeto da classe e atribuida a 
    // um outra variável
    // Cada produto foi tratado de acordo com seu índice na matriz.
    // O código poderia ter sido simplificado com a criação de um atributo
    // id do produto na classe Produto, mas isso ficará para atualizações.

    public ArrayList<ArrayList<Produto>> ListaProdutos() {
        HttpSession sessao;
        ArrayList<ArrayList<Produto>> todos;
        ArrayList<Produto> lista;

        todos = null;
        if (todos == null) {
            todos = new ArrayList<>();
        }
        lista = null;
        if (lista == null) {
            lista = new ArrayList<>();
        }

        Produto obj = new Produto();
        obj.setPreco("12");
        obj.setImagem("1.jpg");
        obj.setDescricao("Bola Rosa");
        lista.add(obj);

        Produto obj2 = new Produto();
        obj2.setPreco("110");
        obj2.setImagem("2.jpg");
        obj2.setDescricao("Bola Azul");
        lista.add(obj2);

        Produto obj3 = new Produto();
        obj3.setPreco("150");
        obj3.setImagem("3.jpg");
        obj3.setDescricao("Bola Vermelha");
        lista.add(obj3);

        Produto obj4 = new Produto();
        obj4.setPreco("100");
        obj4.setImagem("4.jpg");
        obj4.setDescricao("Bola Amarela");
        lista.add(obj4);

        Produto obj5 = new Produto();
        obj5.setPreco("200");
        obj5.setImagem("5.jpg");
        obj5.setDescricao("Bola Preta e branca");
        lista.add(obj5);

        Produto obj6 = new Produto();
        obj6.setPreco("120");
        obj6.setImagem("6.jpg");
        obj6.setDescricao("Bola Branca");
        lista.add(obj6);

        todos.add(lista);

        lista = null;
        if (lista == null) {
            lista = new ArrayList<>();
        }

        Produto obj12 = new Produto();
        obj12.setPreco("200");
        obj12.setImagem("1.jpg");
        obj12.setDescricao("Camisa do Corinthians");
        lista.add(obj12);

        Produto obj22 = new Produto();
        obj22.setPreco("110");
        obj22.setImagem("2.jpg");
        obj22.setDescricao("Camisa do Cruzeiro");
        lista.add(obj22);

        Produto obj32 = new Produto();
        obj32.setPreco("150");
        obj32.setImagem("3.jpg");
        obj32.setDescricao("Camisa do Flamengo");
        lista.add(obj32);

        Produto obj42 = new Produto();
        obj42.setPreco("100");
        obj42.setImagem("4.jpg");
        obj42.setDescricao("Camisa do Palmeiras");
        lista.add(obj42);

        Produto obj52 = new Produto();
        obj52.setPreco("200");
        obj52.setImagem("5.jpg");
        obj52.setDescricao("Camisa do Brasil");
        lista.add(obj52);

        Produto obj62 = new Produto();
        obj62.setPreco("120");
        obj62.setImagem("6.jpg");
        obj62.setDescricao("Camisa do São Paulo");
        lista.add(obj62);

        todos.add(lista);

        lista = null;
        if (lista == null) {
            lista = new ArrayList<>();
        }

        Produto obj13 = new Produto();
        obj13.setPreco("100");
        obj13.setImagem("1.jpg");
        obj13.setDescricao("Caneca do Corinthians");
        lista.add(obj13);

        Produto obj23 = new Produto();
        obj23.setPreco("50");
        obj23.setImagem("2.jpg");
        obj23.setDescricao("Caneca do Cruzeiro");
        lista.add(obj23);

        Produto obj33 = new Produto();
        obj33.setPreco("40");
        obj33.setImagem("3.jpg");
        obj33.setDescricao("Caneca do Flamengo");
        lista.add(obj33);

        Produto obj43 = new Produto();
        obj43.setPreco("1.99");
        obj43.setImagem("4.jpg");
        obj43.setDescricao("Caneca do Palmeiras");
        lista.add(obj43);

        Produto obj53 = new Produto();
        obj53.setPreco("90");
        obj53.setImagem("5.jpg");
        obj53.setDescricao("Caneca do Brasil");
        lista.add(obj53);

        Produto obj63 = new Produto();
        obj63.setPreco("24");
        obj63.setImagem("6.jpg");
        obj63.setDescricao("Caneca do São Paulo");
        lista.add(obj63);

        todos.add(lista);
        return todos;
    }

}
