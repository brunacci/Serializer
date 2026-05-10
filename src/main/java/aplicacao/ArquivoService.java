package aplicacao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ArquivoService {

    public void executarGravacaoDeNomesNoArquivoDeTexto(Scanner teclado) {
        String caminhoDoArquivoDeNomes = "nomes_gravados.txt";
        ArrayList<String> listaDeNomesDigitados = new ArrayList<String>();
        System.out.println("Digite os nomes no console. Digite 0 para terminar.");
        String textoDigitado = "";

        while (true) {
            textoDigitado = teclado.nextLine();

            if (textoDigitado.equals("0")) {
                break;
            }

            listaDeNomesDigitados.add(textoDigitado);
        }
        try {
            gravarNomesNoArquivo(caminhoDoArquivoDeNomes, listaDeNomesDigitados);

            System.out.println("Os nomes foram gravados no arquivo de texto.");
        } catch (IOException erroAoGravar) {
            System.out.println("Erro ao gravar o arquivo de texto.");
        }
    }

    public void executarLeituraDoArquivoEExibirTotalDeLinhas() {
        String caminhoDoArquivoDeNomes = "nomes_gravados.txt";

        try {
            int quantidadeTotalDeLinhas = contarTodasAsLinhas(caminhoDoArquivoDeNomes);

            System.out.println("Quantidade total de linhas no arquivo: " + quantidadeTotalDeLinhas);
        } catch (IOException erroAoLer) {
            System.out.println("Erro ao ler o arquivo de texto.");
        }
    }

    public void executarLeituraDoArquivoEExibirLinhasAteLinhaComExclamacao() {
        String caminhoDoArquivoDeNomes = "nomes_gravados.txt";

        try {
            int quantidadeDeLinhasContadas = contarLinhasAteEncontrarExclamacaoParandoLeitura(caminhoDoArquivoDeNomes);

            System.out.println("Quantidade de linhas até encontrar o caractere \"!\": " + quantidadeDeLinhasContadas);
        } catch (IOException erroAoLer) {
            System.out.println("Erro ao ler o arquivo de texto.");
        }
    }

    public void gravarNomesNoArquivo(String caminhoDoArquivo, ArrayList<String> listaDeNomes) throws IOException {
        FileWriter arquivo = new FileWriter(caminhoDoArquivo);
        BufferedWriter escritor = new BufferedWriter(arquivo);
        int indice = 0;

        while (indice < listaDeNomes.size()) {
            escritor.write(listaDeNomes.get(indice));
            escritor.newLine();
            indice = indice + 1;
        }

        escritor.close();
    }

    public int contarTodasAsLinhas(String caminhoDoArquivo) throws IOException {
        FileReader leitorDeArquivo = new FileReader(caminhoDoArquivo);
        BufferedReader leitorComBuffer = new BufferedReader(leitorDeArquivo);
        int total = 0;
        String linhaAtual = leitorComBuffer.readLine();

        while (linhaAtual != null) {
            total = total + 1;
            linhaAtual = leitorComBuffer.readLine();
        }

        leitorComBuffer.close();

        return total;
    }

    public int contarLinhasAteEncontrarExclamacaoParandoLeitura(String caminhoDoArquivo) throws IOException {
        FileReader leitorDeArquivo = new FileReader(caminhoDoArquivo);
        BufferedReader leitorComBuffer = new BufferedReader(leitorDeArquivo);
        int quantidade = 0;
        String linhaAtual = leitorComBuffer.readLine();

        while (linhaAtual != null) {
            if (linhaAtual.contains("!")) {
                leitorComBuffer.close();

                return quantidade;
            }

            quantidade = quantidade + 1;
            linhaAtual = leitorComBuffer.readLine();
        }

        leitorComBuffer.close();

        return quantidade;
    }
}
