package aplicacao;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class PedidoService {

    public void gravarPedidoNoArquivo(Pedido pedidoASalvar, String nomeDoArquivo) throws IOException {
        FileOutputStream fluxoDeSaida = new FileOutputStream(nomeDoArquivo);
        ObjectOutputStream escritorDeObjetos = new ObjectOutputStream(fluxoDeSaida);

        escritorDeObjetos.writeObject(pedidoASalvar);
        escritorDeObjetos.close();
    }

    public Pedido lerPedidoDoArquivo(String nomeDoArquivo) throws IOException, ClassNotFoundException {
        FileInputStream fluxoDeEntrada = new FileInputStream(nomeDoArquivo);
        ObjectInputStream leitorDeObjetos = new ObjectInputStream(fluxoDeEntrada);
        Pedido pedidoCarregado = (Pedido) leitorDeObjetos.readObject();

        leitorDeObjetos.close();

        return pedidoCarregado;
    }

    public void executarExercicioDoSistemaDePedidos() throws IOException, ClassNotFoundException {
        Produto primeiroProduto = new Produto("Caderno universitário", 12.50);
        Produto segundoProduto = new Produto("Caneta esferográfica", 3.25);

        Pedido pedidoMontado = new Pedido(501);
        pedidoMontado.adicionarProduto(primeiroProduto);
        pedidoMontado.adicionarProduto(segundoProduto);

        String nomeArquivoPedido = "pedido.ser";

        gravarPedidoNoArquivo(pedidoMontado, nomeArquivoPedido);

        Pedido pedidoLidoDoArquivo = lerPedidoDoArquivo(nomeArquivoPedido);

        System.out.println("Código do pedido: " + pedidoLidoDoArquivo.getCodigo());

        ArrayList<Produto> listaQueVeioDoPedido = pedidoLidoDoArquivo.getListaDeProdutos();
        System.out.println("Produtos do pedido:");
        int indiceAtual = 0;
        double valorTotalDoPedido = 0.0;

        while (indiceAtual < listaQueVeioDoPedido.size()) {
            Produto produtoDaVez = listaQueVeioDoPedido.get(indiceAtual);

            System.out.println("- " + produtoDaVez.getNome() + " | Preço: " + produtoDaVez.getPreco());

            valorTotalDoPedido = valorTotalDoPedido + produtoDaVez.getPreco();
            indiceAtual = indiceAtual + 1;
        }

        System.out.println("Valor total do pedido: " + valorTotalDoPedido);
    }
}
