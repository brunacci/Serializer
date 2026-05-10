package aplicacao;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArquivoService servicoDeArquivo = new ArquivoService();
        PessoaService servicoDePessoa = new PessoaService();
        PedidoService servicoDePedido = new PedidoService();

        boolean programaRodando = true;

        while (programaRodando) {
            System.out.println("---------------------------------------------------");
            System.out.println("1 - Gravar nomes no arquivo (Exercício 1)");
            System.out.println("2 - Contar total de linhas do arquivo (Exercício 2)");
            System.out.println("3 - Contar linhas até achar \"!\" (Exercício 2A)");
            System.out.println("4 - Sistema de Cadastro de Pessoas (Exercício 3)");
            System.out.println("5 - Sistema de Pedidos (Exercício 4)");
            System.out.println("0 - Sair");
            System.out.println("Digite a opção desejada:");

            String linhaDaOpcaoPrincipal = teclado.nextLine();
            int opcaoPrincipal = Integer.parseInt(linhaDaOpcaoPrincipal);

            switch (opcaoPrincipal) {
                case 0:
                    programaRodando = false;
                    break;
                case 1:
                    servicoDeArquivo.executarGravacaoDeNomesNoArquivoDeTexto(teclado);
                    break;
                case 2:
                    servicoDeArquivo.executarLeituraDoArquivoEExibirTotalDeLinhas();
                    break;
                case 3:
                    servicoDeArquivo.executarLeituraDoArquivoEExibirLinhasAteLinhaComExclamacao();
                    break;
                case 4:
                    servicoDePessoa.executarSubmenuCadastroDePessoas(teclado);
                    break;
                case 5:
                    try {
                        servicoDePedido.executarExercicioDoSistemaDePedidos();
                    } catch (IOException erroPedido) {
                        System.out.println("Erro ao gravar ou ao ler o arquivo do pedido.");
                    } catch (ClassNotFoundException erroClassePedido) {
                        System.out.println("Erro ao recuperar o pedido do arquivo.");
                    }
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }

        teclado.close();
    }
}
