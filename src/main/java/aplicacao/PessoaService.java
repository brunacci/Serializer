package aplicacao;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class PessoaService {

    private ArrayList<Pessoa> listaDePessoasCadastradas;

    public PessoaService() {
        listaDePessoasCadastradas = new ArrayList<Pessoa>();
    }

    public void serializarListaParaArquivo(ArrayList<Pessoa> listaDePessoas, String nomeDoArquivo) throws IOException {
        FileOutputStream fluxoSaida = new FileOutputStream(nomeDoArquivo);
        ObjectOutputStream gravadorDeObjetos = new ObjectOutputStream(fluxoSaida);

        gravadorDeObjetos.writeObject(listaDePessoas);
        gravadorDeObjetos.close();
    }

    public ArrayList<Pessoa> desserializarListaDoArquivo(String nomeDoArquivo) throws IOException, ClassNotFoundException {
        FileInputStream fluxoEntrada = new FileInputStream(nomeDoArquivo);
        ObjectInputStream leitorDeObjetos = new ObjectInputStream(fluxoEntrada);
        ArrayList<Pessoa> listaRecuperada = (ArrayList<Pessoa>) leitorDeObjetos.readObject();

        leitorDeObjetos.close();

        return listaRecuperada;
    }

    public void executarSubmenuCadastroDePessoas(Scanner teclado) {
        String nomeArquivoPessoas = "pessoas.ser";
        System.out.println("1) Cadastro");
        System.out.println("2) Listagem");
        System.out.println("Digite o número da opção:");
        String linhaOpcao = teclado.nextLine();
        int opcaoEscolhida = Integer.parseInt(linhaOpcao);

        if (opcaoEscolhida == 1) {
            System.out.println("Digite o nome:");

            String nomeInformado = teclado.nextLine();

            System.out.println("Digite a idade:");

            String linhaIdade = teclado.nextLine();
            int idadeInformada = Integer.parseInt(linhaIdade);

            Pessoa novaPessoa = new Pessoa(nomeInformado, idadeInformada);
            listaDePessoasCadastradas.add(novaPessoa);

            System.out.println("Cadastro concluído.");
        } else if (opcaoEscolhida == 2) {
            try {
                serializarListaParaArquivo(listaDePessoasCadastradas, nomeArquivoPessoas);

                ArrayList<Pessoa> listaLidaDoArquivo = desserializarListaDoArquivo(nomeArquivoPessoas);

                System.out.println("Pessoas cadastradas:");

                int i = 0;

                while (i < listaLidaDoArquivo.size()) {
                    System.out.println(listaLidaDoArquivo.get(i).toString());
                    i = i + 1;
                }
            } catch (IOException erroGravacao) {
                System.out.println("Ocorreu um erro ao salvar ou ao ler o arquivo.");
            } catch (ClassNotFoundException erroClasse) {
                System.out.println("Erro ao ler os dados do arquivo.");
            }
        } else {
            System.out.println("Opção inválida.");
        }
    }
}
