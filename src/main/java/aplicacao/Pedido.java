package aplicacao;

import java.io.Serializable;
import java.util.ArrayList;

public class Pedido implements Serializable {

    private int codigo;
    private ArrayList<Produto> listaDeProdutos;

    public Pedido(int codigo) {
        this.codigo = codigo;
        this.listaDeProdutos = new ArrayList<Produto>();
    }

    public int getCodigo() {
        return codigo;
    }

    public ArrayList<Produto> getListaDeProdutos() {
        return listaDeProdutos;
    }

    public void adicionarProduto(Produto produto) {
        listaDeProdutos.add(produto);
    }
}
